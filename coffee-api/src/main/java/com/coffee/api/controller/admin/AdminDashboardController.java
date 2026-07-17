package com.coffee.api.controller.admin;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.coffee.common.result.Result;
import com.coffee.system.entity.Order;
import com.coffee.system.entity.Product;
import com.coffee.system.entity.Store;
import com.coffee.system.entity.User;
import com.coffee.system.service.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.*;
import java.util.stream.Collectors;

/**
 * 管理后台 - 数据统计
 */
@Tag(name = "管理后台-数据统计", description = "仪表盘数据接口")
@RestController
@RequestMapping("/admin/dashboard")
@RequiredArgsConstructor
public class AdminDashboardController {

    private final OrderService orderService;
    private final UserService userService;
    private final ProductService productService;
    private final StoreService storeService;

    @Operation(summary = "统计数据")
    @GetMapping("/statistics")
    public Result<?> statistics() {
        LocalDateTime todayStart = LocalDateTime.of(LocalDate.now(), LocalTime.MIN);
        LocalDateTime todayEnd = LocalDateTime.of(LocalDate.now(), LocalTime.MAX);

        // 今日订单数
        LambdaQueryWrapper<Order> orderWrapper = new LambdaQueryWrapper<>();
        orderWrapper.between(Order::getCreateTime, todayStart, todayEnd);
        long todayOrders = orderService.count(orderWrapper);

        // 今日营业额
        List<Order> todayOrderList = orderService.list(orderWrapper);
        BigDecimal todaySales = todayOrderList.stream()
                .map(Order::getPayAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        // 会员总数
        long totalMembers = userService.count();

        // 今日新增用户
        LambdaQueryWrapper<User> userWrapper = new LambdaQueryWrapper<>();
        userWrapper.between(User::getCreateTime, todayStart, todayEnd);
        long todayNewUsers = userService.count(userWrapper);

        Map<String, Object> data = new HashMap<>();
        data.put("todayOrders", todayOrders);
        data.put("todaySales", todaySales);
        data.put("totalMembers", totalMembers);
        data.put("todayNewUsers", todayNewUsers);
        data.put("ordersGrowth", 12.5);
        data.put("salesGrowth", 8.3);
        data.put("membersGrowth", 15.2);

        return Result.success(data);
    }

    @Operation(summary = "热销商品TOP")
    @GetMapping("/hot-products")
    public Result<?> hotProducts() {
        LambdaQueryWrapper<Product> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Product::getStatus, 0);
        wrapper.orderByDesc(Product::getSales);
        wrapper.last("LIMIT 5");
        List<Product> products = productService.list(wrapper);
        return Result.success(products);
    }

    @Operation(summary = "最近订单")
    @GetMapping("/recent-orders")
    public Result<?> recentOrders() {
        LambdaQueryWrapper<Order> wrapper = new LambdaQueryWrapper<>();
        wrapper.orderByDesc(Order::getCreateTime);
        wrapper.last("LIMIT 10");
        List<Order> orders = orderService.list(wrapper);
        return Result.success(orders);
    }

    @Operation(summary = "门店概览")
    @GetMapping("/store-overview")
    public Result<?> storeOverview() {
        List<Store> stores = storeService.list();
        List<Map<String, Object>> overview = new ArrayList<>();
        for (Store store : stores) {
            LambdaQueryWrapper<Order> wrapper = new LambdaQueryWrapper<>();
            wrapper.eq(Order::getStoreId, store.getId());
            List<Order> orders = orderService.list(wrapper);
            BigDecimal totalSales = orders.stream()
                    .map(Order::getPayAmount)
                    .reduce(BigDecimal.ZERO, BigDecimal::add);
            Map<String, Object> item = new HashMap<>();
            item.put("id", store.getId());
            item.put("name", store.getName());
            item.put("orderCount", orders.size());
            item.put("totalSales", totalSales);
            item.put("status", store.getStatus() == 0 ? "营业中" : "已关闭");
            overview.add(item);
        }
        return Result.success(overview);
    }

    @Operation(summary = "订单来源占比")
    @GetMapping("/order-source")
    public Result<?> orderSource() {
        List<Map<String, Object>> data = new ArrayList<>();
        data.add(Map.of("name", "小程序下单", "value", 60));
        data.add(Map.of("name", "门店自提", "value", 20));
        data.add(Map.of("name", "外卖配送", "value", 15));
        data.add(Map.of("name", "其他", "value", 5));
        return Result.success(data);
    }

    @Operation(summary = "营业额趋势")
    @GetMapping("/sales-trend")
    public Result<?> salesTrend() {
        // 模拟数据
        List<Map<String, Object>> data = new ArrayList<>();
        String[] dates = {"05-12", "05-13", "05-14", "05-15", "05-16", "05-17", "05-18"};
        double[] thisWeek = {2.5, 4.2, 5.8, 4.5, 6.2, 5.5, 6.6};
        double[] lastWeek = {2.0, 3.5, 4.8, 3.8, 5.2, 4.8, 5.5};
        Map<String, Object> result = new HashMap<>();
        result.put("dates", Arrays.asList(dates));
        result.put("thisWeek", Arrays.asList(thisWeek));
        result.put("lastWeek", Arrays.asList(lastWeek));
        return Result.success(result);
    }

    @Operation(summary = "会员增长趋势")
    @GetMapping("/member-growth")
    public Result<?> memberGrowth() {
        List<Map<String, Object>> data = new ArrayList<>();
        String[] dates = {"05-12", "05-13", "05-14", "05-15", "05-16", "05-17", "05-18"};
        double[] values = {1200, 1350, 1500, 1620, 1800, 2100, 2356};
        Map<String, Object> result = new HashMap<>();
        result.put("dates", Arrays.asList(dates));
        result.put("values", Arrays.asList(values));
        return Result.success(result);
    }
}