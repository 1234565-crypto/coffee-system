package com.coffee.system.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.coffee.system.entity.User;

/**
 * 用户服务接口
 */
public interface UserService extends IService<User> {

    /**
     * 根据用户名查询用户
     */
    User getByUsername(String username);

    /**
     * 用户注册
     */
    User register(String username, String password, String nickname);

    /**
     * 更新用户信息
     */
    void updateUser(User user);

    /**
     * 更新用户积分
     */
    void updateIntegral(Long userId, Integer change, String description);
}