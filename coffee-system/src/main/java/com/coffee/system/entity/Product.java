package com.coffee.system.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.coffee.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;

/**
 * 商品实体
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("coffee_product")
public class Product extends BaseEntity {

    /**
     * 商品名称
     */
    private String name;

    /**
     * 商品副标题
     */
    private String subtitle;

    /**
     * 分类ID
     */
    private Long categoryId;

    /**
     * 商品图片
     */
    private String image;

    /**
     * 商品轮播图（JSON数组）
     */
    private String images;

    /**
     * 价格
     */
    private BigDecimal price;

    /**
     * 原价
     */
    private BigDecimal originalPrice;

    /**
     * 库存
     */
    private Integer stock;

    /**
     * 销量
     */
    private Integer sales;

    /**
     * 评分
     */
    private BigDecimal rating;

    /**
     * 状态：0上架 1下架
     */
    private Integer status;

    /**
     * 是否推荐：0否 1是
     */
    private Integer isRecommend;

    /**
     * 是否新品：0否 1是
     */
    private Integer isNew;

    /**
     * 排序
     */
    private Integer sort;

    /**
     * 描述
     */
    private String description;

    /**
     * 规格（JSON）
     */
    private String specs;

    /**
     * 标签（JSON数组）
     */
    private String tags;
}