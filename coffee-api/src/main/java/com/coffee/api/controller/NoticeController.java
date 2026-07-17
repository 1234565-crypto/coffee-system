package com.coffee.api.controller;

import com.coffee.common.result.Result;
import com.coffee.system.entity.Notice;
import com.coffee.system.service.NoticeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * 公告控制器
 */
@Tag(name = "公告管理", description = "公告相关接口")
@RestController
@RequestMapping("/notice")
@RequiredArgsConstructor
public class NoticeController {

    private final NoticeService noticeService;

    @Operation(summary = "公告列表")
    @GetMapping("/list")
    public Result<?> list() {
        List<Notice> notices = noticeService.getList();
        return Result.success(notices);
    }
}