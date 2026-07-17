package com.coffee.system.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.coffee.system.entity.Notice;

import java.util.List;

/**
 * 公告服务接口
 */
public interface NoticeService extends IService<Notice> {

    /**
     * 获取公告列表
     */
    List<Notice> getList();
}