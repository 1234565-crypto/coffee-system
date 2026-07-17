<template>
  <view class="container">
    <scroll-view scroll-x class="category-tab">
      <view class="tab-item" :class="{ active: currentCategory === item.id }" 
            v-for="item in categoryList" :key="item.id" @click="switchCategory(item.id)">
        <text class="tab-text">{{ item.name }}</text>
      </view>
    </scroll-view>
    <scroll-view scroll-y class="product-list">
      <view class="product-item" v-for="item in productList" :key="item.id">
        <view class="product-img-placeholder">
          <text class="product-img-text">{{ item.name.charAt(0) }}</text>
        </view>
        <view class="product-info">
          <text class="product-name">{{ item.name }}</text>
          <text class="product-desc">{{ item.subtitle }}</text>
          <view class="product-bottom">
            <text class="product-price">¥{{ item.price }}</text>
            <view class="add-btn">
              <text class="add-btn-text">+</text>
            </view>
          </view>
        </view>
      </view>
    </scroll-view>
  </view>
</template>

<script>
var allProducts = {
  1: [
    { id: 1, name: '生椰拿铁', subtitle: '椰香浓郁，口感丝滑', price: 36 },
    { id: 2, name: '拿铁', subtitle: '经典意式咖啡', price: 32 },
    { id: 4, name: '焦糖玛奇朵', subtitle: '甜蜜焦香', price: 35 },
    { id: 5, name: '摩卡', subtitle: '巧克力风味', price: 38 }
  ],
  2: [
    { id: 6, name: '燕麦拿铁', subtitle: '植物基新选择', price: 36 },
    { id: 7, name: '椰椰美式', subtitle: '清爽椰香', price: 28 }
  ],
  3: [
    { id: 1, name: '生椰拿铁', subtitle: '椰香浓郁', price: 36 },
    { id: 2, name: '拿铁', subtitle: '经典意式', price: 32 }
  ],
  4: [
    { id: 3, name: '美式咖啡', subtitle: '清爽提神', price: 24 },
    { id: 7, name: '椰椰美式', subtitle: '清爽椰香', price: 28 }
  ],
  5: [
    { id: 8, name: '提拉米苏', subtitle: '意式经典甜品', price: 28 },
    { id: 9, name: '芝士蛋糕', subtitle: '浓郁奶香', price: 32 }
  ]
}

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
      productList: [],
      currentCategory: 1
    }
  },
  onLoad() {
    this.productList = allProducts[1]
  },
  methods: {
    switchCategory(id) {
      this.currentCategory = id
      this.productList = allProducts[id] || []
    }
  }
}
</script>

<style>
.container {
  display: flex;
  height: 100vh;
  background: #f5f5f5;
}
.category-tab {
  width: 180rpx;
  background: #f5f5f5;
}
.tab-item {
  padding: 30rpx 20rpx;
  text-align: center;
}
.tab-item.active {
  background: #fff;
}
.tab-text {
  font-size: 26rpx;
  color: #666;
}
.tab-item.active .tab-text {
  color: #8B4513;
  font-weight: bold;
}
.product-list {
  flex: 1;
  background: #fff;
}
.product-item {
  display: flex;
  padding: 20rpx;
  border-bottom: 1rpx solid #f0f0f0;
}
.product-img-placeholder {
  width: 160rpx;
  height: 160rpx;
  border-radius: 12rpx;
  background: linear-gradient(135deg, #8B4513, #D2691E);
  display: flex;
  align-items: center;
  justify-content: center;
  margin-right: 20rpx;
  flex-shrink: 0;
}
.product-img-text {
  font-size: 48rpx;
  color: #fff;
  font-weight: bold;
}
.product-info {
  flex: 1;
  display: flex;
  flex-direction: column;
  justify-content: space-between;
}
.product-name {
  font-size: 28rpx;
  font-weight: bold;
  color: #333;
}
.product-desc {
  font-size: 24rpx;
  color: #999;
  margin-top: 8rpx;
}
.product-bottom {
  display: flex;
  justify-content: space-between;
  align-items: center;
}
.product-price {
  font-size: 32rpx;
  font-weight: bold;
  color: #8B4513;
}
.add-btn {
  width: 52rpx;
  height: 52rpx;
  border-radius: 50%;
  background: #8B4513;
  display: flex;
  align-items: center;
  justify-content: center;
}
.add-btn-text {
  font-size: 40rpx;
  color: #fff;
}
</style>