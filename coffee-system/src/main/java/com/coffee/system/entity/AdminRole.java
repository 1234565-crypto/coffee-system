package com.coffee.system.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.coffee.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 管理员角色关联实体
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("sys_admin_role")
public class AdminRole extends BaseEntity {

    /**
     * 管理员ID
     */
    private Long adminId;

    /**
     * 角色ID
     */
    private Long roleId;
}