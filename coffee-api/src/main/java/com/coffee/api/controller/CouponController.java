package com.coffee.api.controller;

import com.coffee.common.result.Result;
import com.coffee.system.entity.CouponRecord;
import com.coffee.system.service.CouponService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 优惠券控制器
 */
@Tag(name = "优惠券管理", description = "优惠券相关接口")
@RestController
@RequestMapping("/coupon")
@RequiredArgsConstructor
public class CouponController {

    private final CouponService couponService;

    @Operation(summary = "用户优惠券列表")
    @GetMapping("/list")
    public Result<?> list(@RequestAttribute Long userId, @RequestParam(required = false) Integer status) {
        List<CouponRecord> coupons = couponService.getUserCoupons(userId, status);
        return Result.success(coupons);
    }

    @Operation(summary = "领取优惠券")
    @PostMapping("/claim")
    public Result<?> claim(@RequestAttribute Long userId, @RequestParam Long couponId) {
        couponService.claimCoupon(userId, couponId);
        return Result.success("领取成功");
    }
}