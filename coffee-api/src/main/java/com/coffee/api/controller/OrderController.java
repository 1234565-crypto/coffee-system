package com.coffee.api.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.coffee.common.page.PageResult;
import com.coffee.common.result.Result;
import com.coffee.system.entity.Order;
import com.coffee.system.service.OrderService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

/**
 * 订单控制器
 */
@Tag(name = "订单管理", description = "订单相关接口")
@RestController
@RequestMapping("/order")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @Operation(summary = "创建订单")
    @PostMapping("/create")
    public Result<?> create(@RequestAttribute Long userId, @RequestBody CreateOrderRequest request) {
        Order order = orderService.createOrder(userId, request.getStoreId(), request.getCouponId(), request.getUseIntegral(), request.getRemark());
        return Result.success(order);
    }

    @Operation(summary = "订单列表")
    @GetMapping("/list")
    public Result<?> list(
            @RequestAttribute Long userId,
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize,
            @RequestParam(required = false) Integer status) {
        Page<Order> page = new Page<>(pageNum, pageSize);
        Page<Order> result = orderService.pageQuery(page, userId, status, null);
        return Result.success(PageResult.of(result.getTotal(), result.getRecords(), pageNum, pageSize));
    }

    @Operation(summary = "订单详情")
    @GetMapping("/detail/{id}")
    public Result<?> detail(@PathVariable Long id, @RequestAttribute Long userId) {
        Order order = orderService.getDetail(id, userId);
        return Result.success(order);
    }

    @Operation(summary = "取消订单")
    @PostMapping("/cancel")
    public Result<?> cancel(@RequestParam Long orderId, @RequestAttribute Long userId) {
        orderService.cancelOrder(orderId, userId);
        return Result.success("取消成功");
    }

    @Data
    public static class CreateOrderRequest {
        private Long storeId;
        private Long couponId;
        private Integer useIntegral;
        private String remark;
    }
}