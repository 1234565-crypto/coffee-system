package com.coffee.system.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.coffee.system.entity.Store;

import java.util.List;

/**
 * 门店服务接口
 */
public interface StoreService extends IService<Store> {

    /**
     * 获取门店列表
     */
    List<Store> getList();

    /**
     * 分页查询门店
     */
    Page<Store> pageQuery(Page<Store> page, String keyword, Integer status);
}