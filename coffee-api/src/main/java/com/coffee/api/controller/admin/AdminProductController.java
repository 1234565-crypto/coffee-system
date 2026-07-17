package com.coffee.api.controller.admin;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.coffee.common.page.PageResult;
import com.coffee.common.result.Result;
import com.coffee.system.entity.Product;
import com.coffee.system.service.ProductService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

/**
 * 管理后台 - 商品管理
 */
@Tag(name = "管理后台-商品管理", description = "商品CRUD接口")
@RestController
@RequestMapping("/admin/product")
@RequiredArgsConstructor
public class AdminProductController {

    private final ProductService productService;

    @Operation(summary = "商品列表")
    @GetMapping("/list")
    public Result<?> list(
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize,
            @RequestParam(required = false) Long categoryId,
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) Integer status) {
        Page<Product> page = new Page<>(pageNum, pageSize);
        Page<Product> result = productService.pageQuery(page, categoryId, keyword, status);
        return Result.success(PageResult.of(result.getTotal(), result.getRecords(), pageNum, pageSize));
    }

    @Operation(summary = "商品详情")
    @GetMapping("/detail/{id}")
    public Result<?> detail(@PathVariable Long id) {
        Product product = productService.getById(id);
        return Result.success(product);
    }

    @Operation(summary = "新增商品")
    @PostMapping("/add")
    public Result<?> add(@RequestBody Product product) {
        product.setStatus(1);
        product.setSales(0);
        productService.save(product);
        return Result.success("新增成功");
    }

    @Operation(summary = "编辑商品")
    @PostMapping("/update")
    public Result<?> update(@RequestBody Product product) {
        productService.updateById(product);
        return Result.success("更新成功");
    }

    @Operation(summary = "删除商品")
    @PostMapping("/delete/{id}")
    public Result<?> delete(@PathVariable Long id) {
        productService.removeById(id);
        return Result.success("删除成功");
    }

    @Operation(summary = "商品上下架")
    @PostMapping("/status")
    public Result<?> updateStatus(@RequestParam Long id, @RequestParam Integer status) {
        productService.updateStatus(id, status);
        return Result.success("操作成功");
    }
}