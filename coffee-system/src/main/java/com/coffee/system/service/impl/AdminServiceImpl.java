package com.coffee.system.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.coffee.common.exception.BusinessException;
import com.coffee.common.result.ResultCode;
import com.coffee.system.entity.Admin;
import com.coffee.system.mapper.AdminMapper;
import com.coffee.system.service.AdminService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

/**
 * 管理员服务实现类
 */
@Service
public class AdminServiceImpl extends ServiceImpl<AdminMapper, Admin> implements AdminService {

    private final PasswordEncoder passwordEncoder;

    public AdminServiceImpl(PasswordEncoder passwordEncoder) {
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public Admin getByUsername(String username) {
        LambdaQueryWrapper<Admin> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Admin::getUsername, username);
        return getOne(wrapper);
    }

    @Override
    public Admin login(String username, String password) {
        Admin admin = getByUsername(username);
        if (admin == null) {
            throw new BusinessException(ResultCode.LOGIN_FAIL);
        }
        if (!passwordEncoder.matches(password, admin.getPassword())) {
            throw new BusinessException(ResultCode.LOGIN_FAIL);
        }
        if (admin.getStatus() != 0) {
            throw new BusinessException(ResultCode.USER_DISABLED);
        }
        return admin;
    }

    @Override
    public Page<Admin> pageQuery(Page<Admin> page, String keyword, Integer status) {
        LambdaQueryWrapper<Admin> wrapper = new LambdaQueryWrapper<>();
        wrapper.like(StringUtils.hasText(keyword), Admin::getUsername, keyword);
        wrapper.like(StringUtils.hasText(keyword), Admin::getNickname, keyword);
        wrapper.eq(status != null, Admin::getStatus, status);
        wrapper.orderByDesc(Admin::getCreateTime);
        return page(page, wrapper);
    }
}