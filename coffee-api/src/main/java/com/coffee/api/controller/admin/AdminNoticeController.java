package com.coffee.api.controller.admin;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.coffee.common.page.PageResult;
import com.coffee.common.result.Result;
import com.coffee.system.entity.Notice;
import com.coffee.system.service.NoticeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

/**
 * 管理后台 - 公告管理
 */
@Tag(name = "管理后台-公告管理", description = "公告CRUD接口")
@RestController
@RequestMapping("/admin/notice")
@RequiredArgsConstructor
public class AdminNoticeController {

    private final NoticeService noticeService;

    @Operation(summary = "公告列表")
    @GetMapping("/list")
    public Result<?> list(
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize) {
        Page<Notice> page = new Page<>(pageNum, pageSize);
        LambdaQueryWrapper<Notice> wrapper = new LambdaQueryWrapper<>();
        wrapper.orderByDesc(Notice::getCreateTime);
        Page<Notice> result = noticeService.page(page, wrapper);
        return Result.success(PageResult.of(result.getTotal(), result.getRecords(), pageNum, pageSize));
    }

    @Operation(summary = "公告详情")
    @GetMapping("/detail/{id}")
    public Result<?> detail(@PathVariable Long id) {
        Notice notice = noticeService.getById(id);
        return Result.success(notice);
    }

    @Operation(summary = "新增公告")
    @PostMapping("/add")
    public Result<?> add(@RequestBody Notice notice) {
        noticeService.save(notice);
        return Result.success("新增成功");
    }

    @Operation(summary = "编辑公告")
    @PostMapping("/update")
    public Result<?> update(@RequestBody Notice notice) {
        noticeService.updateById(notice);
        return Result.success("更新成功");
    }

    @Operation(summary = "删除公告")
    @PostMapping("/delete/{id}")
    public Result<?> delete(@PathVariable Long id) {
        noticeService.removeById(id);
        return Result.success("删除成功");
    }
}