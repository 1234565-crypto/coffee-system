package com.coffee.api.controller;

import com.coffee.common.result.Result;
import com.coffee.system.entity.Favorite;
import com.coffee.system.service.FavoriteService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 收藏控制器
 */
@Tag(name = "收藏管理", description = "收藏相关接口")
@RestController
@RequestMapping("/favorite")
@RequiredArgsConstructor
public class FavoriteController {

    private final FavoriteService favoriteService;

    @Operation(summary = "添加收藏")
    @PostMapping("/add")
    public Result<?> add(@RequestAttribute Long userId, @RequestParam Long productId) {
        favoriteService.addFavorite(userId, productId);
        return Result.success("收藏成功");
    }

    @Operation(summary = "取消收藏")
    @PostMapping("/remove")
    public Result<?> remove(@RequestAttribute Long userId, @RequestParam Long productId) {
        favoriteService.removeFavorite(userId, productId);
        return Result.success("取消收藏成功");
    }

    @Operation(summary = "收藏列表")
    @GetMapping("/list")
    public Result<?> list(@RequestAttribute Long userId) {
        List<Favorite> favorites = favoriteService.getUserFavorites(userId);
        return Result.success(favorites);
    }

    @Operation(summary = "检查是否收藏")
    @GetMapping("/check")
    public Result<?> check(@RequestAttribute Long userId, @RequestParam Long productId) {
        boolean isFavorite = favoriteService.isFavorite(userId, productId);
        return Result.success(isFavorite);
    }
}