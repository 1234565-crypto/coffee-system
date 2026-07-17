<template>
  <view class="container">
    <view class="header">
      <text class="location-text">国贸店</text>
      <view class="search-bar">
        <text class="search-text">搜索商品</text>
      </view>
    </view>

    <view class="banner">
      <view class="banner-content">
        <text class="banner-title">一杯好咖啡</text>
        <text class="banner-sub">开启美好一天</text>
      </view>
    </view>

    <view class="notice">
      <text class="notice-icon">!</text>
      <text class="notice-text">欢迎使用咖啡时光，新用户首单立减5元！</text>
    </view>

    <view class="category-nav">
      <view class="category-item" v-for="item in categoryList" :key="item.id">
        <text class="category-name">{{ item.name }}</text>
      </view>
    </view>

    <view class="function-entry">
      <view class="entry-item">
        <view class="entry-icon entry-pickup">
          <text class="entry-icon-text">自</text>
        </view>
        <text class="entry-text">自取</text>
      </view>
      <view class="entry-item">
        <view class="entry-icon entry-takeaway">
          <text class="entry-icon-text">外</text>
        </view>
        <text class="entry-text">外卖</text>
      </view>
      <view class="entry-item">
        <view class="entry-icon entry-member">
          <text class="entry-icon-text">员</text>
        </view>
        <text class="entry-text">会员码</text>
      </view>
      <view class="entry-item">
        <view class="entry-icon entry-coupon">
          <text class="entry-icon-text">券</text>
        </view>
        <text class="entry-text">优惠券</text>
      </view>
    </view>

    <view class="section">
      <view class="section-header">
        <text class="section-title">推荐饮品</text>
        <text class="section-more">更多</text>
      </view>
      <scroll-view scroll-x class="product-scroll">
        <view class="product-card" v-for="item in hotProducts" :key="item.id">
          <view class="product-img-placeholder">
            <text class="product-img-text">{{ item.name.charAt(0) }}</text>
          </view>
          <text class="product-name">{{ item.name }}</text>
          <view class="product-bottom">
            <text class="product-price">¥{{ item.price }}</text>
            <view class="add-btn">
              <text class="add-btn-text">+</text>
            </view>
          </view>
        </view>
      </scroll-view>
    </view>

    <view class="section">
      <view class="section-header">
        <text class="section-title">新品推荐</text>
        <text class="section-more">更多</text>
      </view>
      <scroll-view scroll-x class="product-scroll">
        <view class="product-card" v-for="item in newProducts" :key="item.id">
          <view class="product-img-placeholder new">
            <text class="product-img-text">{{ item.name.charAt(0) }}</text>
          </view>
          <text class="product-name">{{ item.name }}</text>
          <view class="product-bottom">
            <text class="product-price">¥{{ item.price }}</text>
            <view class="add-btn">
              <text class="add-btn-text">+</text>
            </view>
          </view>
        </view>
      </scroll-view>
    </view>
  </view>
</template>

<script>
export default {
  data() {
    return {
      categoryList: [
        { id: 1, name: '经典咖啡' },
        { id: 2, name: '特调饮品' },
        { id: 3, name: '拿铁系列' },
        { id: 4, name: '美式系列' },
        { id: 5, name: '甜品小食' }
      ],
      hotProducts: [
        { id: 1, name: '生椰拿铁', price: 36 },
        { id: 2, name: '拿铁', price: 32 },
        { id: 3, name: '美式咖啡', price: 24 },
        { id: 4, name: '焦糖玛奇朵', price: 35 },
        { id: 5, name: '摩卡', price: 38 }
      ],
      newProducts: [
        { id: 6, name: '燕麦拿铁', price: 36 },
        { id: 7, name: '椰椰美式', price: 28 },
        { id: 8, name: '厚乳拿铁', price: 34 }
      ]
    }
  }
}
</script>

<style>
.container {
  padding-bottom: 20rpx;
  background: #f5f5f5;
}
.header {
  display: flex;
  align-items: center;
  padding: 20rpx 30rpx;
  background: #fff;
}
.location-text {
  font-size: 28rpx;
  color: #333;
  margin-right: 30rpx;
}
.search-bar {
  flex: 1;
  height: 64rpx;
  background: #f5f5f5;
  border-radius: 32rpx;
  display: flex;
  align-items: center;
  padding: 0 24rpx;
}
.search-text {
  font-size: 26rpx;
  color: #999;
}
.banner {
  margin: 20rpx;
  border-radius: 16rpx;
  overflow: hidden;
}
.banner-content {
  height: 300rpx;
  background: linear-gradient(135deg, #8B4513, #D2691E);
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
}
.banner-title {
  font-size: 48rpx;
  font-weight: bold;
  color: #fff;
}
.banner-sub {
  font-size: 28rpx;
  color: rgba(255,255,255,0.8);
  margin-top: 12rpx;
}
.notice {
  display: flex;
  align-items: center;
  height: 72rpx;
  padding: 0 30rpx;
  background: #fff8f0;
  margin: 0 20rpx;
  border-radius: 12rpx;
}
.notice-icon {
  width: 32rpx;
  height: 32rpx;
  background: #ff6600;
  color: #fff;
  border-radius: 50%;
  font-size: 20rpx;
  text-align: center;
  line-height: 32rpx;
  margin-right: 16rpx;
}
.notice-text {
  font-size: 26rpx;
  color: #666;
}
.category-nav {
  display: flex;
  flex-wrap: wrap;
  padding: 20rpx;
  background: #fff;
  margin-top: 20rpx;
}
.category-item {
  width: 20%;
  display: flex;
  flex-direction: column;
  align-items: center;
  margin-bottom: 20rpx;
}
.category-name {
  font-size: 24rpx;
  color: #333;
}
.function-entry {
  display: flex;
  justify-content: space-around;
  padding: 30rpx;
  background: #fff;
  margin-top: 20rpx;
}
.entry-item {
  display: flex;
  flex-direction: column;
  align-items: center;
}
.entry-icon {
  width: 96rpx;
  height: 96rpx;
  border-radius: 24rpx;
  display: flex;
  align-items: center;
  justify-content: center;
  margin-bottom: 10rpx;
}
.entry-pickup { background: #8B4513; }
.entry-takeaway { background: #228B22; }
.entry-member { background: #DAA520; }
.entry-coupon { background: #FF4500; }
.entry-icon-text {
  font-size: 28rpx;
  color: #fff;
}
.entry-text {
  font-size: 24rpx;
  color: #333;
}
.section {
  margin-top: 20rpx;
  background: #fff;
  padding: 30rpx;
}
.section-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 20rpx;
}
.section-title {
  font-size: 32rpx;
  font-weight: bold;
  color: #333;
}
.section-more {
  font-size: 26rpx;
  color: #999;
}
.product-scroll {
  white-space: nowrap;
}
.product-card {
  display: inline-block;
  width: 240rpx;
  margin-right: 20rpx;
  background: #f8f8f8;
  border-radius: 16rpx;
  overflow: hidden;
}
.product-img-placeholder {
  width: 240rpx;
  height: 240rpx;
  background: linear-gradient(135deg, #8B4513, #D2691E);
  display: flex;
  align-items: center;
  justify-content: center;
}
.product-img-placeholder.new {
  background: linear-gradient(135deg, #228B22, #32CD32);
}
.product-img-text {
  font-size: 64rpx;
  color: #fff;
  font-weight: bold;
}
.product-name {
  display: block;
  font-size: 26rpx;
  color: #333;
  padding: 10rpx 16rpx;
  white-space: nowrap;
  overflow: hidden;
  text-overflow: ellipsis;
}
.product-bottom {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 0 16rpx 16rpx;
}
.product-price {
  font-size: 30rpx;
  font-weight: bold;
  color: #8B4513;
}
.add-btn {
  width: 48rpx;
  height: 48rpx;
  border-radius: 50%;
  background: #8B4513;
  display: flex;
  align-items: center;
  justify-content: center;
}
.add-btn-text {
  font-size: 36rpx;
  color: #fff;
}
</style>