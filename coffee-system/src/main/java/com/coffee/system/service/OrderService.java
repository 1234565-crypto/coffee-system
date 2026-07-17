package com.coffee.system.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.coffee.system.entity.Order;

/**
 * 订单服务接口
 */
public interface OrderService extends IService<Order> {

    /**
     * 创建订单
     */
    Order createOrder(Long userId, Long storeId, Long couponId, Integer useIntegral, String remark);

    /**
     * 分页查询订单
     */
    Page<Order> pageQuery(Page<Order> page, Long userId, Integer status, String orderNo);

    /**
     * 取消订单
     */
    void cancelOrder(Long orderId, Long userId);

    /**
     * 获取订单详情
     */
    Order getDetail(Long orderId, Long userId);
}