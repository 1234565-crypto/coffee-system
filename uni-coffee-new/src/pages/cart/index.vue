<template>
  <view class="container">
    <view class="empty">
      <text class="empty-text">购物车空空如也</text>
      <view class="empty-btn" @click="goOrder">
        <text class="empty-btn-text">去点单</text>
      </view>
    </view>
  </view>
</template>

<script>
export default {
  methods: {
    goOrder() {
      uni.switchTab({ url: '/pages/order/index' })
    }
  }
}
</script>

<style>
.container {
  min-height: 100vh;
  background: #f5f5f5;
}
.empty {
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  height: 60vh;
}
.empty-text {
  font-size: 28rpx;
  color: #999;
  margin-bottom: 30rpx;
}
.empty-btn {
  padding: 20rpx 60rpx;
  background: #8B4513;
  border-radius: 40rpx;
}
.empty-btn-text {
  font-size: 28rpx;
  color: #fff;
}
</style>