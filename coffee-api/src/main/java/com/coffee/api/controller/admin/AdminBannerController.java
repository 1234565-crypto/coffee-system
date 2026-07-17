package com.coffee.api.controller.admin;

import com.coffee.common.result.Result;
import com.coffee.system.entity.Banner;
import com.coffee.system.service.BannerService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 管理后台 - 轮播图管理
 */
@Tag(name = "管理后台-轮播图管理", description = "轮播图CRUD接口")
@RestController
@RequestMapping("/admin/banner")
@RequiredArgsConstructor
public class AdminBannerController {

    private final BannerService bannerService;

    @Operation(summary = "轮播图列表")
    @GetMapping("/list")
    public Result<?> list() {
        List<Banner> list = bannerService.list();
        return Result.success(list);
    }

    @Operation(summary = "轮播图详情")
    @GetMapping("/detail/{id}")
    public Result<?> detail(@PathVariable Long id) {
        Banner banner = bannerService.getById(id);
        return Result.success(banner);
    }

    @Operation(summary = "新增轮播图")
    @PostMapping("/add")
    public Result<?> add(@RequestBody Banner banner) {
        bannerService.save(banner);
        return Result.success("新增成功");
    }

    @Operation(summary = "编辑轮播图")
    @PostMapping("/update")
    public Result<?> update(@RequestBody Banner banner) {
        bannerService.updateById(banner);
        return Result.success("更新成功");
    }

    @Operation(summary = "删除轮播图")
    @PostMapping("/delete/{id}")
    public Result<?> delete(@PathVariable Long id) {
        bannerService.removeById(id);
        return Result.success("删除成功");
    }
}