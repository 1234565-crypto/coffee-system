package com.coffee.system.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.coffee.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 公告实体
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("coffee_notice")
public class Notice extends BaseEntity {

    /**
     * 标题
     */
    private String title;

    /**
     * 内容
     */
    private String content;

    /**
     * 类型：1系统公告 2活动公告 3订单通知
     */
    private Integer type;

    /**
     * 状态：0草稿 1已发布
     */
    private Integer status;

    /**
     * 排序
     */
    private Integer sort;
}