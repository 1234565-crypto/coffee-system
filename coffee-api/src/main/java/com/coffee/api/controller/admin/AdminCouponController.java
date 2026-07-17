package com.coffee.api.controller.admin;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.coffee.common.page.PageResult;
import com.coffee.common.result.Result;
import com.coffee.system.entity.Coupon;
import com.coffee.system.service.CouponService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

/**
 * 管理后台 - 优惠券管理
 */
@Tag(name = "管理后台-优惠券管理", description = "优惠券管理接口")
@RestController
@RequestMapping("/admin/coupon")
@RequiredArgsConstructor
public class AdminCouponController {

    private final CouponService couponService;

    @Operation(summary = "优惠券列表")
    @GetMapping("/list")
    public Result<?> list(
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize,
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) Integer status) {
        Page<Coupon> page = new Page<>(pageNum, pageSize);
        Page<Coupon> result = couponService.pageQuery(page, keyword, status);
        return Result.success(PageResult.of(result.getTotal(), result.getRecords(), pageNum, pageSize));
    }

    @Operation(summary = "优惠券详情")
    @GetMapping("/detail/{id}")
    public Result<?> detail(@PathVariable Long id) {
        Coupon coupon = couponService.getById(id);
        return Result.success(coupon);
    }

    @Operation(summary = "创建优惠券")
    @PostMapping("/add")
    public Result<?> add(@RequestBody Coupon coupon) {
        coupon.setUsed(0);
        couponService.save(coupon);
        return Result.success("创建成功");
    }

    @Operation(summary = "编辑优惠券")
    @PostMapping("/update")
    public Result<?> update(@RequestBody Coupon coupon) {
        couponService.updateById(coupon);
        return Result.success("更新成功");
    }

    @Operation(summary = "删除优惠券")
    @PostMapping("/delete/{id}")
    public Result<?> delete(@PathVariable Long id) {
        couponService.removeById(id);
        return Result.success("删除成功");
    }
}