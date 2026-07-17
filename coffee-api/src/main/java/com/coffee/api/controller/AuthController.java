package com.coffee.api.controller;

import com.coffee.common.result.Result;
import com.coffee.framework.utils.JwtUtils;
import com.coffee.system.entity.Admin;
import com.coffee.system.entity.User;
import com.coffee.system.service.AdminService;
import com.coffee.system.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

/**
 * 认证控制器
 */
@Tag(name = "认证管理", description = "登录注册相关接口")
@RestController
@RequestMapping
@RequiredArgsConstructor
public class AuthController {

    private final UserService userService;
    private final AdminService adminService;
    private final JwtUtils jwtUtils;

    @Operation(summary = "用户登录")
    @PostMapping("/login")
    public Result<?> login(@RequestBody LoginRequest request) {
        User user = userService.getByUsername(request.getUsername());
        if (user == null) {
            return Result.error("用户不存在");
        }
        // TODO: 验证密码
        String token = jwtUtils.generateToken(user.getId(), user.getUsername());
        Map<String, Object> data = new HashMap<>();
        data.put("token", token);
        data.put("userInfo", user);
        return Result.success(data);
    }

    @Operation(summary = "管理员登录")
    @PostMapping("/admin/login")
    public Result<?> adminLogin(@RequestBody LoginRequest request) {
        Admin admin = adminService.login(request.getUsername(), request.getPassword());
        String token = jwtUtils.generateToken(admin.getId(), admin.getUsername());
        Map<String, Object> data = new HashMap<>();
        data.put("token", token);
        data.put("adminInfo", admin);
        return Result.success(data);
    }

    @Operation(summary = "用户注册")
    @PostMapping("/register")
    public Result<?> register(@RequestBody RegisterRequest request) {
        User user = userService.register(request.getUsername(), request.getPassword(), request.getNickname());
        return Result.success("注册成功", user);
    }

    @Operation(summary = "获取用户信息")
    @GetMapping("/user/info")
    public Result<?> getUserInfo(@RequestAttribute Long userId) {
        User user = userService.getById(userId);
        return Result.success(user);
    }

    @Operation(summary = "获取管理员信息")
    @GetMapping("/admin/info")
    public Result<?> getAdminInfo(@RequestAttribute Long userId) {
        Admin admin = adminService.getById(userId);
        return Result.success(admin);
    }

    @Data
    public static class LoginRequest {
        private String username;
        private String password;
    }

    @Data
    public static class RegisterRequest {
        private String username;
        private String password;
        private String nickname;
    }
}