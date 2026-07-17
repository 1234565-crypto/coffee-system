package com.coffee.system.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.coffee.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 意见反馈实体
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("coffee_feedback")
public class Feedback extends BaseEntity {

    /**
     * 用户ID
     */
    private Long userId;

    /**
     * 内容
     */
    private String content;

    /**
     * 联系方式
     */
    private String contact;

    /**
     * 图片（JSON数组）
     */
    private String images;

    /**
     * 状态：0待处理 1已处理
     */
    private Integer status;

    /**
     * 回复内容
     */
    private String reply;
}