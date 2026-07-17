package com.coffee.system.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.coffee.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 优惠券实体
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("coffee_coupon")
public class Coupon extends BaseEntity {

    /**
     * 优惠券名称
     */
    private String name;

    /**
     * 类型：1满减 2折扣 3无门槛
     */
    private Integer type;

    /**
     * 优惠金额/折扣
     */
    private BigDecimal value;

    /**
     * 最低消费金额
     */
    private BigDecimal minAmount;

    /**
     * 发放数量
     */
    private Integer total;

    /**
     * 已领取数量
     */
    private Integer used;

    /**
     * 每人限领数量
     */
    private Integer limitPerUser;

    /**
     * 开始时间
     */
    private LocalDateTime startTime;

    /**
     * 结束时间
     */
    private LocalDateTime endTime;

    /**
     * 状态：0未开始 1进行中 2已结束
     */
    private Integer status;

    /**
     * 描述
     */
    private String description;
}