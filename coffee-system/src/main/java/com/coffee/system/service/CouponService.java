package com.coffee.system.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.coffee.system.entity.Coupon;
import com.coffee.system.entity.CouponRecord;

import java.util.List;

/**
 * 优惠券服务接口
 */
public interface CouponService extends IService<Coupon> {

    /**
     * 获取用户优惠券列表
     */
    List<CouponRecord> getUserCoupons(Long userId, Integer status);

    /**
     * 领取优惠券
     */
    void claimCoupon(Long userId, Long couponId);

    /**
     * 分页查询优惠券
     */
    Page<Coupon> pageQuery(Page<Coupon> page, String keyword, Integer status);
}