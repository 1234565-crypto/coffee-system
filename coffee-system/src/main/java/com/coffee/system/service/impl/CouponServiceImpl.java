package com.coffee.system.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.coffee.common.exception.BusinessException;
import com.coffee.common.result.ResultCode;
import com.coffee.system.entity.Coupon;
import com.coffee.system.entity.CouponRecord;
import com.coffee.system.mapper.CouponMapper;
import com.coffee.system.mapper.CouponRecordMapper;
import com.coffee.system.service.CouponService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 优惠券服务实现类
 */
@Service
@RequiredArgsConstructor
public class CouponServiceImpl extends ServiceImpl<CouponMapper, Coupon> implements CouponService {

    private final CouponRecordMapper couponRecordMapper;

    @Override
    public List<CouponRecord> getUserCoupons(Long userId, Integer status) {
        LambdaQueryWrapper<CouponRecord> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(CouponRecord::getUserId, userId);
        wrapper.eq(status != null, CouponRecord::getStatus, status);
        wrapper.orderByDesc(CouponRecord::getCreateTime);
        return couponRecordMapper.selectList(wrapper);
    }

    @Override
    @Transactional
    public void claimCoupon(Long userId, Long couponId) {
        Coupon coupon = getById(couponId);
        if (coupon == null) {
            throw new BusinessException(ResultCode.COUPON_NOT_FOUND);
        }

        // 检查是否在有效期内
        LocalDateTime now = LocalDateTime.now();
        if (now.isBefore(coupon.getStartTime()) || now.isAfter(coupon.getEndTime())) {
            throw new BusinessException("优惠券不在有效期内");
        }

        // 检查是否已领完
        if (coupon.getUsed() >= coupon.getTotal()) {
            throw new BusinessException("优惠券已领完");
        }

        // 检查每人限领数量
        if (coupon.getLimitPerUser() != null && coupon.getLimitPerUser() > 0) {
            LambdaQueryWrapper<CouponRecord> wrapper = new LambdaQueryWrapper<>();
            wrapper.eq(CouponRecord::getUserId, userId);
            wrapper.eq(CouponRecord::getCouponId, couponId);
            Long count = couponRecordMapper.selectCount(wrapper);
            if (count >= coupon.getLimitPerUser()) {
                throw new BusinessException("已达到领取上限");
            }
        }

        // 创建用户优惠券记录
        CouponRecord record = new CouponRecord();
        record.setUserId(userId);
        record.setCouponId(couponId);
        record.setCouponName(coupon.getName());
        record.setStatus(0);
        record.setExpireTime(coupon.getEndTime());
        couponRecordMapper.insert(record);

        // 更新已领取数量
        coupon.setUsed(coupon.getUsed() + 1);
        updateById(coupon);
    }

    @Override
    public Page<Coupon> pageQuery(Page<Coupon> page, String keyword, Integer status) {
        LambdaQueryWrapper<Coupon> wrapper = new LambdaQueryWrapper<>();
        wrapper.like(StringUtils.hasText(keyword), Coupon::getName, keyword);
        wrapper.eq(status != null, Coupon::getStatus, status);
        wrapper.orderByDesc(Coupon::getCreateTime);
        return page(page, wrapper);
    }
}