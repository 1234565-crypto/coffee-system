package com.coffee.system.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.coffee.common.exception.BusinessException;
import com.coffee.common.result.ResultCode;
import com.coffee.system.entity.*;
import com.coffee.system.mapper.*;
import com.coffee.system.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/**
 * 订单服务实现类
 */
@Service
@RequiredArgsConstructor
public class OrderServiceImpl extends ServiceImpl<OrderMapper, Order> implements OrderService {

    private final CartMapper cartMapper;
    private final OrderItemMapper orderItemMapper;
    private final StoreMapper storeMapper;
    private final CouponRecordMapper couponRecordMapper;
    private final UserMapper userMapper;

    @Override
    @Transactional
    public Order createOrder(Long userId, Long storeId, Long couponId, Integer useIntegral, String remark) {
        // 获取购物车商品
        LambdaQueryWrapper<Cart> cartWrapper = new LambdaQueryWrapper<>();
        cartWrapper.eq(Cart::getUserId, userId);
        cartWrapper.eq(Cart::getIsSelected, 1);
        List<Cart> cartItems = cartMapper.selectList(cartWrapper);

        if (cartItems.isEmpty()) {
            throw new BusinessException("购物车为空");
        }

        // 获取门店信息
        Store store = storeMapper.selectById(storeId);
        if (store == null) {
            throw new BusinessException(ResultCode.DATA_NOT_FOUND);
        }

        // 计算总金额
        AtomicReference<BigDecimal> totalAmount = new AtomicReference<>(BigDecimal.ZERO);
        cartItems.forEach(item -> {
            BigDecimal subtotal = item.getPrice().multiply(BigDecimal.valueOf(item.getQuantity()));
            totalAmount.updateAndGet(v -> v.add(subtotal));
        });

        // 优惠计算
        BigDecimal discountAmount = BigDecimal.ZERO;
        BigDecimal couponAmount = BigDecimal.ZERO;
        BigDecimal integralAmount = BigDecimal.ZERO;

        // 优惠券抵扣
        if (couponId != null) {
            CouponRecord couponRecord = couponRecordMapper.selectById(couponId);
            if (couponRecord != null && couponRecord.getStatus() == 0) {
                // TODO: 根据优惠券类型计算抵扣金额
                couponAmount = BigDecimal.valueOf(5); // 示例优惠5元
            }
        }

        // 积分抵扣
        if (useIntegral != null && useIntegral > 0) {
            User user = userMapper.selectById(userId);
            if (user != null && user.getIntegral() >= useIntegral) {
                integralAmount = BigDecimal.valueOf(useIntegral).divide(BigDecimal.valueOf(100), 2, BigDecimal.ROUND_HALF_UP);
            }
        }

        // 计算实付金额
        BigDecimal payAmount = totalAmount.get().subtract(couponAmount).subtract(integralAmount);
        if (payAmount.compareTo(BigDecimal.ZERO) < 0) {
            payAmount = BigDecimal.ZERO;
        }

        // 生成订单号
        String orderNo = "CO" + LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss"))
                + String.format("%04d", (int) (Math.random() * 10000));

        // 生成取餐码
        String pickupCode = String.format("%04d", (int) (Math.random() * 10000));

        // 创建订单
        Order order = new Order();
        order.setOrderNo(orderNo);
        order.setUserId(userId);
        order.setStoreId(storeId);
        order.setStoreName(store.getName());
        order.setTotalAmount(totalAmount.get());
        order.setDiscountAmount(discountAmount);
        order.setPayAmount(payAmount);
        order.setUseIntegral(useIntegral != null ? useIntegral : 0);
        order.setIntegralAmount(integralAmount);
        order.setCouponId(couponId);
        order.setCouponAmount(couponAmount);
        order.setPayType(1);
        order.setPayStatus(0);
        order.setStatus(0);
        order.setPickupType(1);
        order.setExpectTime(LocalDateTime.now().plusMinutes(15));
        order.setRemark(remark);
        order.setPickupCode(pickupCode);
        baseMapper.insert(order);

        // 创建订单项
        cartItems.forEach(cart -> {
            OrderItem orderItem = new OrderItem();
            orderItem.setOrderId(order.getId());
            orderItem.setProductId(cart.getProductId());
            orderItem.setProductName(cart.getProductName());
            orderItem.setProductImage(cart.getProductImage());
            orderItem.setSpecName(cart.getSpecName());
            orderItem.setPrice(cart.getPrice());
            orderItem.setQuantity(cart.getQuantity());
            orderItem.setSubtotal(cart.getPrice().multiply(BigDecimal.valueOf(cart.getQuantity())));
            orderItemMapper.insert(orderItem);
        });

        // 清空购物车
        cartMapper.delete(cartWrapper);

        // 更新优惠券状态
        if (couponId != null) {
            CouponRecord couponRecord = couponRecordMapper.selectById(couponId);
            if (couponRecord != null) {
                couponRecord.setStatus(1);
                couponRecord.setUseTime(LocalDateTime.now());
                couponRecord.setOrderId(order.getId());
                couponRecordMapper.updateById(couponRecord);
            }
        }

        // 扣除积分
        if (useIntegral != null && useIntegral > 0) {
            User user = userMapper.selectById(userId);
            if (user != null) {
                user.setIntegral(user.getIntegral() - useIntegral);
                userMapper.updateById(user);
            }
        }

        return order;
    }

    @Override
    public Page<Order> pageQuery(Page<Order> page, Long userId, Integer status, String orderNo) {
        LambdaQueryWrapper<Order> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(userId != null, Order::getUserId, userId);
        wrapper.eq(status != null, Order::getStatus, status);
        wrapper.like(StringUtils.hasText(orderNo), Order::getOrderNo, orderNo);
        wrapper.orderByDesc(Order::getCreateTime);
        return page(page, wrapper);
    }

    @Override
    @Transactional
    public void cancelOrder(Long orderId, Long userId) {
        Order order = baseMapper.selectById(orderId);
        if (order == null) {
            throw new BusinessException(ResultCode.ORDER_NOT_FOUND);
        }
        if (!order.getUserId().equals(userId)) {
            throw new BusinessException(ResultCode.FORBIDDEN);
        }
        if (order.getStatus() != 0) {
            throw new BusinessException(ResultCode.ORDER_STATUS_ERROR);
        }

        // 更新订单状态
        order.setStatus(4);
        baseMapper.updateById(order);

        // 退还积分
        if (order.getUseIntegral() > 0) {
            User user = userMapper.selectById(userId);
            if (user != null) {
                user.setIntegral(user.getIntegral() + order.getUseIntegral());
                userMapper.updateById(user);
            }
        }

        // 退还优惠券
        if (order.getCouponId() != null) {
            CouponRecord couponRecord = couponRecordMapper.selectById(order.getCouponId());
            if (couponRecord != null) {
                couponRecord.setStatus(0);
                couponRecord.setUseTime(null);
                couponRecord.setOrderId(null);
                couponRecordMapper.updateById(couponRecord);
            }
        }
    }

    @Override
    public Order getDetail(Long orderId, Long userId) {
        Order order = baseMapper.selectById(orderId);
        if (order == null) {
            throw new BusinessException(ResultCode.ORDER_NOT_FOUND);
        }
        if (userId != null && !order.getUserId().equals(userId)) {
            throw new BusinessException(ResultCode.FORBIDDEN);
        }
        return order;
    }
}