package com.coffee.system.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.coffee.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 订单实体
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("coffee_order")
public class Order extends BaseEntity {

    /**
     * 订单号
     */
    private String orderNo;

    /**
     * 用户ID
     */
    private Long userId;

    /**
     * 门店ID
     */
    private Long storeId;

    /**
     * 门店名称
     */
    private String storeName;

    /**
     * 总金额
     */
    private BigDecimal totalAmount;

    /**
     * 优惠金额
     */
    private BigDecimal discountAmount;

    /**
     * 实付金额
     */
    private BigDecimal payAmount;

    /**
     * 使用积分
     */
    private Integer useIntegral;

    /**
     * 积分抵扣金额
     */
    private BigDecimal integralAmount;

    /**
     * 优惠券ID
     */
    private Long couponId;

    /**
     * 优惠券抵扣金额
     */
    private BigDecimal couponAmount;

    /**
     * 支付方式：1微信支付 2支付宝 3余额
     */
    private Integer payType;

    /**
     * 支付状态：0未支付 1已支付 2已退款
     */
    private Integer payStatus;

    /**
     * 订单状态：0待支付 1制作中 2待取餐 3已完成 4已取消
     */
    private Integer status;

    /**
     * 取餐方式：1自取 2外卖
     */
    private Integer pickupType;

    /**
     * 预计取餐时间
     */
    private LocalDateTime expectTime;

    /**
     * 实际取餐时间
     */
    private LocalDateTime pickupTime;

    /**
     * 备注
     */
    private String remark;

    /**
     * 联系人姓名
     */
    private String contactName;

    /**
     * 联系人电话
     */
    private String contactPhone;

    /**
     * 取餐码
     */
    private String pickupCode;
}