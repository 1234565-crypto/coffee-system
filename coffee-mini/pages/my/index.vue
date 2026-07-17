<template>
  <view class="container">
    <view class="user-card">
      <view class="avatar-placeholder">
        <text class="avatar-text">U</text>
      </view>
      <text class="nickname">点击登录</text>
    </view>
    <view class="menu-list">
      <view class="menu-item">
        <text class="menu-text">我的订单</text>
        <text class="menu-arrow">></text>
      </view>
      <view class="menu-item">
        <text class="menu-text">会员码</text>
        <text class="menu-arrow">></text>
      </view>
      <view class="menu-item">
        <text class="menu-text">积分商城</text>
        <text class="menu-arrow">></text>
      </view>
      <view class="menu-item">
        <text class="menu-text">优惠券</text>
        <text class="menu-arrow">></text>
      </view>
      <view class="menu-item">
        <text class="menu-text">我的收藏</text>
        <text class="menu-arrow">></text>
      </view>
      <view class="menu-item">
        <text class="menu-text">设置</text>
        <text class="menu-arrow">></text>
      </view>
    </view>
  </view>
</template>

<script>
export default {
  data() {
    return {}
  }
}
</script>

<style>
.container {
  min-height: 100vh;
  background: #f5f5f5;
}
.user-card {
  display: flex;
  align-items: center;
  padding: 60rpx 30rpx;
  background: linear-gradient(135deg, #8B4513, #D2691E);
}
.avatar-placeholder {
  width: 120rpx;
  height: 120rpx;
  border-radius: 50%;
  background: rgba(255,255,255,0.3);
  display: flex;
  align-items: center;
  justify-content: center;
}
.avatar-text {
  font-size: 48rpx;
  color: #fff;
  font-weight: bold;
}
.nickname {
  font-size: 32rpx;
  color: #fff;
  margin-left: 24rpx;
}
.menu-list {
  margin: 20rpx;
  background: #fff;
  border-radius: 16rpx;
}
.menu-item {
  display: flex;
  align-items: center;
  justify-content: space-between;
  padding: 30rpx;
  border-bottom: 1rpx solid #f0f0f0;
}
.menu-text {
  font-size: 28rpx;
  color: #333;
}
.menu-arrow {
  font-size: 28rpx;
  color: #999;
}
</style>