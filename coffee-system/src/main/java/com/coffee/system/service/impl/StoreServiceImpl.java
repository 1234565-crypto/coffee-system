package com.coffee.system.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.coffee.system.entity.Store;
import com.coffee.system.mapper.StoreMapper;
import com.coffee.system.service.StoreService;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.List;

/**
 * 门店服务实现类
 */
@Service
public class StoreServiceImpl extends ServiceImpl<StoreMapper, Store> implements StoreService {

    @Override
    public List<Store> getList() {
        LambdaQueryWrapper<Store> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Store::getStatus, 0);
        wrapper.orderByAsc(Store::getSort);
        return list(wrapper);
    }

    @Override
    public Page<Store> pageQuery(Page<Store> page, String keyword, Integer status) {
        LambdaQueryWrapper<Store> wrapper = new LambdaQueryWrapper<>();
        wrapper.like(StringUtils.hasText(keyword), Store::getName, keyword);
        wrapper.eq(status != null, Store::getStatus, status);
        wrapper.orderByAsc(Store::getSort);
        return page(page, wrapper);
    }
}