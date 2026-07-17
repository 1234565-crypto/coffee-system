package com.coffee.system.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.coffee.system.entity.Admin;

/**
 * 管理员服务接口
 */
public interface AdminService extends IService<Admin> {

    /**
     * 根据用户名查询管理员
     */
    Admin getByUsername(String username);

    /**
     * 管理员登录
     */
    Admin login(String username, String password);

    /**
     * 分页查询管理员
     */
    Page<Admin> pageQuery(Page<Admin> page, String keyword, Integer status);
}