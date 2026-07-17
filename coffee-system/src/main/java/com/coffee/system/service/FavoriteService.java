package com.coffee.system.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.coffee.system.entity.Favorite;

import java.util.List;

/**
 * 收藏服务接口
 */
public interface FavoriteService extends IService<Favorite> {

    /**
     * 添加收藏
     */
    void addFavorite(Long userId, Long productId);

    /**
     * 取消收藏
     */
    void removeFavorite(Long userId, Long productId);

    /**
     * 获取用户收藏列表
     */
    List<Favorite> getUserFavorites(Long userId);

    /**
     * 检查是否已收藏
     */
    boolean isFavorite(Long userId, Long productId);
}