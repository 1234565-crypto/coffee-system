package com.coffee.system.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.coffee.system.entity.Product;
import com.coffee.system.mapper.ProductMapper;
import com.coffee.system.service.ProductService;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.List;

/**
 * 商品服务实现类
 */
@Service
public class ProductServiceImpl extends ServiceImpl<ProductMapper, Product> implements ProductService {

    @Override
    public Page<Product> pageQuery(Page<Product> page, Long categoryId, String keyword, Integer status) {
        LambdaQueryWrapper<Product> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(categoryId != null, Product::getCategoryId, categoryId);
        wrapper.like(StringUtils.hasText(keyword), Product::getName, keyword);
        wrapper.eq(status != null, Product::getStatus, status);
        wrapper.orderByAsc(Product::getSort);
        return page(page, wrapper);
    }

    @Override
    public List<Product> getHotProducts(Integer limit) {
        LambdaQueryWrapper<Product> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Product::getStatus, 0);
        wrapper.eq(Product::getIsRecommend, 1);
        wrapper.orderByDesc(Product::getSales);
        wrapper.last("LIMIT " + limit);
        return list(wrapper);
    }

    @Override
    public List<Product> getNewProducts(Integer limit) {
        LambdaQueryWrapper<Product> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Product::getStatus, 0);
        wrapper.eq(Product::getIsNew, 1);
        wrapper.orderByDesc(Product::getCreateTime);
        wrapper.last("LIMIT " + limit);
        return list(wrapper);
    }

    @Override
    public List<Product> getProductsByCategoryId(Long categoryId) {
        LambdaQueryWrapper<Product> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Product::getCategoryId, categoryId);
        wrapper.eq(Product::getStatus, 0);
        wrapper.orderByAsc(Product::getSort);
        return list(wrapper);
    }

    @Override
    public void updateStatus(Long id, Integer status) {
        Product product = getById(id);
        if (product != null) {
            product.setStatus(status);
            updateById(product);
        }
    }
}