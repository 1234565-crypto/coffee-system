<template>
  <view class="container">
    <view class="product-img-large">
      <text class="product-img-letter">咖</text>
    </view>
    <view class="product-info">
      <text class="price">¥36</text>
      <text class="name">生椰拿铁</text>
      <text class="subtitle">椰香浓郁，口感丝滑</text>
      <text class="sales">已售 532 杯</text>
    </view>
    <view class="detail-section">
      <text class="detail-title">商品详情</text>
      <text class="detail-content">精选优质阿拉比卡咖啡豆，搭配新鲜椰浆，打造丝滑醇厚的口感。冷热皆宜，四季畅饮。</text>
    </view>
    <view class="bottom-bar">
      <view class="fav-btn">
        <text class="fav-text">收藏</text>
      </view>
      <view class="add-cart-btn">
        <text class="add-cart-text">加入购物车</text>
      </view>
      <view class="buy-btn">
        <text class="buy-text">立即购买</text>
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
  padding-bottom: 120rpx;
  background: #f5f5f5;
}
.product-img-large {
  width: 100%;
  height: 600rpx;
  background: linear-gradient(135deg, #8B4513, #D2691E);
  display: flex;
  align-items: center;
  justify-content: center;
}
.product-img-letter {
  font-size: 160rpx;
  color: rgba(255,255,255,0.5);
  font-weight: bold;
}
.product-info {
  padding: 30rpx;
  background: #fff;
}
.price {
  font-size: 44rpx;
  font-weight: bold;
  color: #8B4513;
}
.name {
  display: block;
  font-size: 32rpx;
  font-weight: bold;
  color: #333;
  margin-top: 16rpx;
}
.subtitle {
  display: block;
  font-size: 26rpx;
  color: #999;
  margin-top: 8rpx;
}
.sales {
  display: block;
  font-size: 24rpx;
  color: #999;
  margin-top: 16rpx;
}
.detail-section {
  margin-top: 20rpx;
  padding: 30rpx;
  background: #fff;
}
.detail-title {
  display: block;
  font-size: 28rpx;
  font-weight: bold;
  color: #333;
  margin-bottom: 16rpx;
}
.detail-content {
  font-size: 26rpx;
  color: #666;
  line-height: 40rpx;
}
.bottom-bar {
  position: fixed;
  bottom: 0;
  left: 0;
  right: 0;
  height: 100rpx;
  background: #fff;
  display: flex;
  align-items: center;
  padding: 0 20rpx;
  border-top: 1rpx solid #f0f0f0;
}
.fav-btn {
  padding: 0 30rpx;
}
.fav-text {
  font-size: 22rpx;
  color: #999;
}
.add-cart-btn {
  flex: 1;
  height: 72rpx;
  background: #FFD700;
  border-radius: 36rpx;
  display: flex;
  align-items: center;
  justify-content: center;
  margin: 0 10rpx;
}
.add-cart-text {
  font-size: 28rpx;
  color: #8B4513;
}
.buy-btn {
  flex: 1;
  height: 72rpx;
  background: #8B4513;
  border-radius: 36rpx;
  display: flex;
  align-items: center;
  justify-content: center;
  margin: 0 10rpx;
}
.buy-text {
  font-size: 28rpx;
  color: #fff;
}
</style>