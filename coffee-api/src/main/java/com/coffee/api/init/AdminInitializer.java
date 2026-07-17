package com.coffee.api.init;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.coffee.system.entity.Admin;
import com.coffee.system.mapper.AdminMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

/**
 * 初始化管理员账号
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class AdminInitializer implements CommandLineRunner {

    private final AdminMapper adminMapper;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        LambdaQueryWrapper<Admin> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Admin::getUsername, "admin");
        Admin admin = adminMapper.selectOne(wrapper);

        if (admin == null) {
            // 创建默认管理员
            admin = new Admin();
            admin.setId(1L);
            admin.setUsername("admin");
            admin.setPassword(passwordEncoder.encode("123456"));
            admin.setNickname("超级管理员");
            admin.setStatus(0);
            adminMapper.insert(admin);
            log.info("已创建默认管理员账号: admin / 123456");
        } else {
            // 确保密码正确
            if (!passwordEncoder.matches("123456", admin.getPassword())) {
                admin.setPassword(passwordEncoder.encode("123456"));
                adminMapper.updateById(admin);
                log.info("已重置管理员密码为: 123456");
            }
        }
    }
}