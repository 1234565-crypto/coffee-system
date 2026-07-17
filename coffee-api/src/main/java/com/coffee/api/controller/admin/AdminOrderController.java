package com.coffee.api.controller.admin;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.coffee.common.page.PageResult;
import com.coffee.common.result.Result;
import com.coffee.system.entity.Order;
import com.coffee.system.entity.OrderItem;
import com.coffee.system.mapper.OrderItemMapper;
import com.coffee.system.service.OrderService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * 管理后台 - 订单管理
 */
@Tag(name = "管理后台-订单管理", description = "订单管理接口")
@RestController
@RequestMapping("/admin/order")
@RequiredArgsConstructor
public class AdminOrderController {

    private final OrderService orderService;
    private final OrderItemMapper orderItemMapper;

    @Operation(summary = "订单列表")
    @GetMapping("/list")
    public Result<?> list(
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize,
            @RequestParam(required = false) Integer status,
            @RequestParam(required = false) String orderNo) {
        Page<Order> page = new Page<>(pageNum, pageSize);
        Page<Order> result = orderService.pageQuery(page, null, status, orderNo);
        return Result.success(PageResult.of(result.getTotal(), result.getRecords(), pageNum, pageSize));
    }

    @Operation(summary = "订单详情")
    @GetMapping("/detail/{id}")
    public Result<?> detail(@PathVariable Long id) {
        Order order = orderService.getDetail(id, null);
        // 查询订单项
        List<OrderItem> items = orderItemMapper.selectList(
                new com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper<OrderItem>()
                        .eq(OrderItem::getOrderId, id));
        Map<String, Object> data = new java.util.HashMap<>();
        data.put("order", order);
        data.put("items", items);
        return Result.success(data);
    }

    @Operation(summary = "更新订单状态")
    @PostMapping("/status")
    public Result<?> updateStatus(@RequestParam Long id, @RequestParam Integer status) {
        Order order = orderService.getById(id);
        if (order == null) {
            return Result.error("订单不存在");
        }
        order.setStatus(status);
        orderService.updateById(order);
        return Result.success("操作成功");
    }

    @Operation(summary = "制作完成")
    @PostMapping("/complete/{id}")
    public Result<?> complete(@PathVariable Long id) {
        Order order = orderService.getById(id);
        if (order == null) {
            return Result.error("订单不存在");
        }
        order.setStatus(2);
        orderService.updateById(order);
        return Result.success("操作成功");
    }

    @Operation(summary = "已取餐")
    @PostMapping("/pickup/{id}")
    public Result<?> pickup(@PathVariable Long id) {
        Order order = orderService.getById(id);
        if (order == null) {
            return Result.error("订单不存在");
        }
        order.setStatus(3);
        order.setPickupTime(java.time.LocalDateTime.now());
        orderService.updateById(order);
        return Result.success("操作成功");
    }
}