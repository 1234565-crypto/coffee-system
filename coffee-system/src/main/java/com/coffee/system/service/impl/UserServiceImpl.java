package com.coffee.system.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.coffee.common.constant.CommonConstant;
import com.coffee.common.exception.BusinessException;
import com.coffee.common.result.ResultCode;
import com.coffee.system.entity.IntegralRecord;
import com.coffee.system.entity.User;
import com.coffee.system.mapper.IntegralRecordMapper;
import com.coffee.system.mapper.UserMapper;
import com.coffee.system.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

/**
 * 用户服务实现类
 */
@Service
@RequiredArgsConstructor
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements UserService {

    private final PasswordEncoder passwordEncoder;
    private final IntegralRecordMapper integralRecordMapper;

    @Override
    public User getByUsername(String username) {
        LambdaQueryWrapper<User> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(User::getUsername, username);
        return getOne(wrapper);
    }

    @Override
    @Transactional
    public User register(String username, String password, String nickname) {
        // 检查用户名是否已存在
        User existingUser = getByUsername(username);
        if (existingUser != null) {
            throw new BusinessException(ResultCode.USER_ALREADY_EXISTS);
        }

        // 创建用户
        User user = new User();
        user.setUsername(username);
        user.setPassword(passwordEncoder.encode(password));
        user.setNickname(nickname != null ? nickname : username);
        user.setMemberId("M" + UUID.randomUUID().toString().replace("-", "").substring(0, 8).toUpperCase());
        user.setIntegral(0);
        user.setStatus(CommonConstant.STATUS_NORMAL);
        user.setGender(CommonConstant.GENDER_UNKNOWN);
        save(user);

        return user;
    }

    @Override
    @Transactional
    public void updateUser(User user) {
        User existingUser = getById(user.getId());
        if (existingUser == null) {
            throw new BusinessException(ResultCode.USER_NOT_FOUND);
        }
        updateById(user);
    }

    @Override
    @Transactional
    public void updateIntegral(Long userId, Integer change, String description) {
        User user = getById(userId);
        if (user == null) {
            throw new BusinessException(ResultCode.USER_NOT_FOUND);
        }

        // 更新积分
        Integer newIntegral = user.getIntegral() + change;
        if (newIntegral < 0) {
            newIntegral = 0;
        }
        user.setIntegral(newIntegral);
        updateById(user);

        // 记录积分变化
        IntegralRecord record = new IntegralRecord();
        record.setUserId(userId);
        record.setChange(change);
        record.setAfterIntegral(newIntegral);
        record.setType(change > 0 ? 2 : 4);
        record.setDescription(description);
        integralRecordMapper.insert(record);
    }
}