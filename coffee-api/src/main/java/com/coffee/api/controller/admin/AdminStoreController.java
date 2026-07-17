package com.coffee.api.controller.admin;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.coffee.common.page.PageResult;
import com.coffee.common.result.Result;
import com.coffee.system.entity.Store;
import com.coffee.system.service.StoreService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;

/**
 * 管理后台 - 门店管理
 */
@Tag(name = "管理后台-门店管理", description = "门店CRUD接口")
@RestController
@RequestMapping("/admin/store")
@RequiredArgsConstructor
public class AdminStoreController {

    private final StoreService storeService;

    @Operation(summary = "门店列表")
    @GetMapping("/list")
    public Result<?> list(
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize,
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) Integer status) {
        Page<Store> page = new Page<>(pageNum, pageSize);
        LambdaQueryWrapper<Store> wrapper = new LambdaQueryWrapper<>();
        wrapper.like(StringUtils.hasText(keyword), Store::getName, keyword);
        wrapper.eq(status != null, Store::getStatus, status);
        wrapper.orderByAsc(Store::getSort);
        Page<Store> result = storeService.page(page, wrapper);
        return Result.success(PageResult.of(result.getTotal(), result.getRecords(), pageNum, pageSize));
    }

    @Operation(summary = "门店详情")
    @GetMapping("/detail/{id}")
    public Result<?> detail(@PathVariable Long id) {
        Store store = storeService.getById(id);
        return Result.success(store);
    }

    @Operation(summary = "新增门店")
    @PostMapping("/add")
    public Result<?> add(@RequestBody Store store) {
        storeService.save(store);
        return Result.success("新增成功");
    }

    @Operation(summary = "编辑门店")
    @PostMapping("/update")
    public Result<?> update(@RequestBody Store store) {
        storeService.updateById(store);
        return Result.success("更新成功");
    }

    @Operation(summary = "删除门店")
    @PostMapping("/delete/{id}")
    public Result<?> delete(@PathVariable Long id) {
        storeService.removeById(id);
        return Result.success("删除成功");
    }

    @Operation(summary = "更新门店状态")
    @PostMapping("/status")
    public Result<?> updateStatus(@RequestParam Long id, @RequestParam Integer status) {
        Store store = storeService.getById(id);
        if (store == null) {
            return Result.error("门店不存在");
        }
        store.setStatus(status);
        storeService.updateById(store);
        return Result.success("操作成功");
    }
}