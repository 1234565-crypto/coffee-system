package com.coffee.api.controller;

import com.coffee.common.result.Result;
import com.coffee.system.entity.Cart;
import com.coffee.system.service.CartService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 购物车控制器
 */
@Tag(name = "购物车管理", description = "购物车相关接口")
@RestController
@RequestMapping("/cart")
@RequiredArgsConstructor
public class CartController {

    private final CartService cartService;

    @Operation(summary = "添加购物车")
    @PostMapping("/add")
    public Result<?> add(@RequestAttribute Long userId, @RequestBody AddCartRequest request) {
        cartService.addToCart(userId, request.getProductId(), request.getSpecName(), request.getQuantity(), request.getStoreId());
        return Result.success("添加成功");
    }

    @Operation(summary = "购物车列表")
    @GetMapping("/list")
    public Result<?> list(@RequestAttribute Long userId) {
        List<Cart> list = cartService.getCartList(userId);
        return Result.success(list);
    }

    @Operation(summary = "更新数量")
    @PostMapping("/update")
    public Result<?> update(@RequestParam Long cartId, @RequestParam Integer quantity) {
        cartService.updateQuantity(cartId, quantity);
        return Result.success("更新成功");
    }

    @Operation(summary = "删除商品")
    @PostMapping("/delete")
    public Result<?> delete(@RequestParam Long cartId) {
        cartService.deleteFromCart(cartId);
        return Result.success("删除成功");
    }

    @Operation(summary = "清空购物车")
    @PostMapping("/clear")
    public Result<?> clear(@RequestAttribute Long userId) {
        cartService.clearCart(userId);
        return Result.success("清空成功");
    }

    @Data
    public static class AddCartRequest {
        private Long productId;
        private String specName;
        private Integer quantity;
        private Long storeId;
    }
}