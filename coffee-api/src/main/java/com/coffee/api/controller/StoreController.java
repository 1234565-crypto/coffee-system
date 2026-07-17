package com.coffee.api.controller;

import com.coffee.common.result.Result;
import com.coffee.system.entity.Store;
import com.coffee.system.service.StoreService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * 门店控制器
 */
@Tag(name = "门店管理", description = "门店相关接口")
@RestController
@RequestMapping("/store")
@RequiredArgsConstructor
public class StoreController {

    private final StoreService storeService;

    @Operation(summary = "门店列表")
    @GetMapping("/list")
    public Result<?> list() {
        List<Store> stores = storeService.getList();
        return Result.success(stores);
    }
}