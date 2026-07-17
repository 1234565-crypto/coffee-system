package com.coffee.api.controller;

import com.coffee.common.result.Result;
import com.coffee.system.entity.Banner;
import com.coffee.system.service.BannerService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * 轮播图控制器
 */
@Tag(name = "轮播图管理", description = "轮播图相关接口")
@RestController
@RequestMapping("/banner")
@RequiredArgsConstructor
public class BannerController {

    private final BannerService bannerService;

    @Operation(summary = "轮播图列表")
    @GetMapping("/list")
    public Result<?> list() {
        List<Banner> banners = bannerService.getList();
        return Result.success(banners);
    }
}