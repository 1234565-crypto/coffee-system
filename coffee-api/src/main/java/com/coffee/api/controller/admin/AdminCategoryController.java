package com.coffee.api.controller.admin;

import com.coffee.common.result.Result;
import com.coffee.system.entity.Category;
import com.coffee.system.service.CategoryService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 管理后台 - 分类管理
 */
@Tag(name = "管理后台-分类管理", description = "分类CRUD接口")
@RestController
@RequestMapping("/admin/category")
@RequiredArgsConstructor
public class AdminCategoryController {

    private final CategoryService categoryService;

    @Operation(summary = "分类列表")
    @GetMapping("/list")
    public Result<?> list() {
        List<Category> list = categoryService.list();
        return Result.success(list);
    }

    @Operation(summary = "新增分类")
    @PostMapping("/add")
    public Result<?> add(@RequestBody Category category) {
        categoryService.save(category);
        return Result.success("新增成功");
    }

    @Operation(summary = "编辑分类")
    @PostMapping("/update")
    public Result<?> update(@RequestBody Category category) {
        categoryService.updateById(category);
        return Result.success("更新成功");
    }

    @Operation(summary = "删除分类")
    @PostMapping("/delete/{id}")
    public Result<?> delete(@PathVariable Long id) {
        categoryService.removeById(id);
        return Result.success("删除成功");
    }
}