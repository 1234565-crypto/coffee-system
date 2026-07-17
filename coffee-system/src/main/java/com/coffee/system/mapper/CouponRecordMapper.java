package com.coffee.system.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.coffee.system.entity.CouponRecord;
import org.apache.ibatis.annotations.Mapper;

/**
 * 用户优惠券记录Mapper
 */
@Mapper
public interface CouponRecordMapper extends BaseMapper<CouponRecord> {
}