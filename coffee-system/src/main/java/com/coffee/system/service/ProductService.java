package com.coffee.system.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.coffee.system.entity.Product;

import java.util.List;

/**
 * 商品服务接口
 */
public interface ProductService extends IService<Product> {

    /**
     * 分页查询商品
     */
    Page<Product> pageQuery(Page<Product> page, Long categoryId, String keyword, Integer status);

    /**
     * 获取热门商品
     */
    List<Product> getHotProducts(Integer limit);

    /**
     * 获取新品推荐
     */
    List<Product> getNewProducts(Integer limit);

    /**
     * 获取分类下的商品
     */
    List<Product> getProductsByCategoryId(Long categoryId);

    /**
     * 商品上下架
     */
    void updateStatus(Long id, Integer status);
}