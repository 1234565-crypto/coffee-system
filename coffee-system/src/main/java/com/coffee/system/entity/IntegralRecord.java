package com.coffee.system.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.coffee.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 积分记录实体
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("coffee_integral_record")
public class IntegralRecord extends BaseEntity {

    /**
     * 用户ID
     */
    private Long userId;

    /**
     * 积分变化
     */
    private Integer change;

    /**
     * 变化后积分
     */
    private Integer afterIntegral;

    /**
     * 类型：1消费获得 2签到获得 3活动获得 4消费使用 5过期
     */
    private Integer type;

    /**
     * 描述
     */
    private String description;

    /**
     * 订单ID
     */
    private Long orderId;
}