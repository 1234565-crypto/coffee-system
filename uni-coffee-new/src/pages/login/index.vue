<template>
  <view class="container">
    <view class="login-card">
      <text class="title">咖啡时光</text>
      <text class="subtitle">开启美好一天</text>
      <view class="form">
        <input class="input" v-model="username" placeholder="请输入用户名" />
        <input class="input" v-model="password" type="password" placeholder="请输入密码" />
        <button class="login-btn" @click="handleLogin">登录</button>
      </view>
    </view>
  </view>
</template>

<script>
export default {
  data() {
    return {
      username: '',
      password: ''
    }
  },
  methods: {
    handleLogin() {
      if (!this.username || !this.password) {
        uni.showToast({ title: '请输入账号密码', icon: 'none' })
        return
      }
      uni.showToast({ title: '登录成功', icon: 'success' })
      setTimeout(() => {
        uni.switchTab({ url: '/pages/index/index' })
      }, 1500)
    }
  }
}
</script>

<style>
.container {
  min-height: 100vh;
  background: linear-gradient(135deg, #8B4513, #D2691E);
  display: flex;
  align-items: center;
  justify-content: center;
}
.login-card {
  width: 85%;
  background: #fff;
  border-radius: 24rpx;
  padding: 60rpx 40rpx;
}
.title {
  display: block;
  text-align: center;
  font-size: 40rpx;
  font-weight: bold;
  color: #333;
}
.subtitle {
  display: block;
  text-align: center;
  font-size: 26rpx;
  color: #999;
  margin-top: 10rpx;
  margin-bottom: 50rpx;
}
.input {
  height: 88rpx;
  background: #f5f5f5;
  border-radius: 44rpx;
  padding: 0 30rpx;
  font-size: 28rpx;
  margin-bottom: 30rpx;
}
.login-btn {
  width: 100%;
  height: 88rpx;
  background: #8B4513;
  color: #fff;
  border-radius: 44rpx;
  font-size: 30rpx;
  display: flex;
  align-items: center;
  justify-content: center;
  margin-top: 20rpx;
}
</style>