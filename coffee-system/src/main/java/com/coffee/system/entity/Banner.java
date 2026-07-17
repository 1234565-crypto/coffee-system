package com.coffee.system.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.coffee.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 轮播图实体
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("coffee_banner")
public class Banner extends BaseEntity {

    /**
     * 标题
     */
    private String title;

    /**
     * 图片
     */
    private String image;

    /**
     * 链接类型：1商品 2活动 3外链
     */
    private Integer linkType;

    /**
     * 链接地址
     */
    private String linkUrl;

    /**
     * 排序
     */
    private Integer sort;

    /**
     * 状态：0显示 1不显示
     */
    private Integer status;
}