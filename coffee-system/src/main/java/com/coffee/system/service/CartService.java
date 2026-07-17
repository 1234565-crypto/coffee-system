package com.coffee.system.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.coffee.system.entity.Cart;

import java.util.List;

/**
 * 购物车服务接口
 */
public interface CartService extends IService<Cart> {

    /**
     * 添加购物车
     */
    void addToCart(Long userId, Long productId, String specName, Integer quantity, Long storeId);

    /**
     * 获取购物车列表
     */
    List<Cart> getCartList(Long userId);

    /**
     * 更新购物车商品数量
     */
    void updateQuantity(Long cartId, Integer quantity);

    /**
     * 删除购物车商品
     */
    void deleteFromCart(Long cartId);

    /**
     * 清空购物车
     */
    void clearCart(Long userId);
}