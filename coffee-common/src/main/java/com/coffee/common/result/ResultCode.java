package com.coffee.common.result;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 状态码枚举
 */
@Getter
@AllArgsConstructor
public enum ResultCode {

    SUCCESS(200, "操作成功"),
    FAIL(500, "操作失败"),

    // 认证相关
    UNAUTHORIZED(401, "未登录或Token已过期"),
    FORBIDDEN(403, "没有权限"),
    LOGIN_FAIL(401, "用户名或密码错误"),
    TOKEN_INVALID(401, "Token无效"),
    TOKEN_EXPIRED(401, "Token已过期"),

    // 参数相关
    PARAM_ERROR(400, "参数错误"),
    PARAM_MISSING(400, "参数缺失"),
    PARAM_TYPE_ERROR(400, "参数类型错误"),

    // 业务相关
    DATA_NOT_FOUND(404, "数据不存在"),
    DATA_ALREADY_EXISTS(409, "数据已存在"),
    DATA_SAVE_FAIL(500, "数据保存失败"),
    DATA_UPDATE_FAIL(500, "数据更新失败"),
    DATA_DELETE_FAIL(500, "数据删除失败"),

    // 用户相关
    USER_NOT_FOUND(404, "用户不存在"),
    USER_ALREADY_EXISTS(409, "用户已存在"),
    USER_PASSWORD_ERROR(401, "密码错误"),
    USER_DISABLED(403, "用户已被禁用"),

    // 商品相关
    PRODUCT_NOT_FOUND(404, "商品不存在"),
    PRODUCT_OFF_SHELF(400, "商品已下架"),
    PRODUCT_STOCK_NOT_ENOUGH(400, "商品库存不足"),

    // 订单相关
    ORDER_NOT_FOUND(404, "订单不存在"),
    ORDER_STATUS_ERROR(400, "订单状态异常"),
    ORDER_CREATE_FAIL(500, "订单创建失败"),

    // 优惠券相关
    COUPON_NOT_FOUND(404, "优惠券不存在"),
    COUPON_NOT_AVAILABLE(400, "优惠券不可用"),
    COUPON_ALREADY_USED(400, "优惠券已使用"),

    // 系统错误
    SYSTEM_ERROR(500, "系统异常"),
    SERVICE_UNAVAILABLE(503, "服务不可用");

    private final Integer code;
    private final String message;
}