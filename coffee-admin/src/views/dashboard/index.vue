<template>
  <div class="dashboard-container">
    <!-- 统计卡片 -->
    <el-row :gutter="20" class="stat-row">
      <el-col :span="6">
        <el-card class="stat-card">
          <div class="stat-card__title">今日订单数</div>
          <div class="stat-card__value">{{ statistics.todayOrders }}</div>
          <div class="stat-card__footer">
            较昨日 <span class="up">↑ {{ statistics.ordersGrowth }}%</span>
          </div>
        </el-card>
      </el-col>
      <el-col :span="6">
        <el-card class="stat-card">
          <div class="stat-card__title">今日营业额</div>
          <div class="stat-card__value">¥ {{ statistics.todaySales }}</div>
          <div class="stat-card__footer">
            较昨日 <span class="up">↑ {{ statistics.salesGrowth }}%</span>
          </div>
        </el-card>
      </el-col>
      <el-col :span="6">
        <el-card class="stat-card">
          <div class="stat-card__title">会员总数</div>
          <div class="stat-card__value">{{ statistics.totalMembers }}</div>
          <div class="stat-card__footer">
            较昨日 <span class="up">↑ {{ statistics.membersGrowth }}%</span>
          </div>
        </el-card>
      </el-col>
      <el-col :span="6">
        <el-card class="stat-card">
          <div class="stat-card__title">积分总数</div>
          <div class="stat-card__value">{{ statistics.totalIntegral }}</div>
          <div class="stat-card__footer">
            较昨日 <span class="up">↑ {{ statistics.integralGrowth }}%</span>
          </div>
        </el-card>
      </el-col>
    </el-row>

    <el-row :gutter="20">
      <!-- 营业额统计 -->
      <el-col :span="16">
        <el-card>
          <template #header>
            <div class="card-header">
              <span>营业额统计</span>
              <el-radio-group v-model="dateType" size="small">
                <el-radio-button label="week">本周</el-radio-button>
                <el-radio-button label="month">本月</el-radio-button>
              </el-radio-group>
            </div>
          </template>
          <div ref="salesChartRef" class="chart-container"></div>
        </el-card>
      </el-col>

      <!-- 订单来源占比 -->
      <el-col :span="8">
        <el-card>
          <template #header>
            <span>订单来源占比</span>
          </template>
          <div ref="sourceChartRef" class="chart-container"></div>
        </el-card>
      </el-col>
    </el-row>

    <el-row :gutter="20" style="margin-top: 20px;">
      <!-- 最新订单 -->
      <el-col :span="12">
        <el-card>
          <template #header>
            <span>最新订单</span>
          </template>
          <el-table :data="recentOrders" stripe>
            <el-table-column prop="orderNo" label="订单号" width="140" />
            <el-table-column prop="nickname" label="会员" width="80" />
            <el-table-column prop="productName" label="商品" />
            <el-table-column prop="amount" label="金额" width="80" />
            <el-table-column prop="status" label="状态" width="80">
              <template #default="{ row }">
                <el-tag :type="getStatusType(row.status)">{{ getStatusText(row.status) }}</el-tag>
              </template>
            </el-table-column>
            <el-table-column prop="createTime" label="下单时间" width="140" />
          </el-table>
        </el-card>
      </el-col>

      <!-- 热销商品TOP5 -->
      <el-col :span="12">
        <el-card>
          <template #header>
            <span>热销商品TOP5</span>
          </template>
          <div class="hot-products">
            <div v-for="(item, index) in hotProducts" :key="index" class="hot-item">
              <div class="hot-rank" :class="'rank-' + (index + 1)">{{ index + 1 }}</div>
              <div class="hot-info">
                <div class="hot-name">{{ item.name }}</div>
                <div class="hot-sales">{{ item.sales }} 杯</div>
              </div>
            </div>
          </div>
        </el-card>
      </el-col>
    </el-row>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import * as echarts from 'echarts'

const dateType = ref('week')
const salesChartRef = ref()
const sourceChartRef = ref()

// 模拟数据
const statistics = ref({
  todayOrders: 128,
  ordersGrowth: 12.5,
  todaySales: '6,598.00',
  salesGrowth: 8.3,
  totalMembers: 2356,
  membersGrowth: 15.2,
  totalIntegral: '56,890',
  integralGrowth: 9.8
})

const recentOrders = ref([
  { orderNo: '202405180001', nickname: '张小明', productName: '拿铁 x1', amount: '¥32.00', status: 3, createTime: '05-18 10:23' },
  { orderNo: '202405180002', nickname: '李思思', productName: '美式咖啡 x1', amount: '¥24.00', status: 1, createTime: '05-18 10:22' },
  { orderNo: '202405180003', nickname: '王大海', productName: '生椰拿铁 x1', amount: '¥36.00', status: 3, createTime: '05-18 10:21' },
  { orderNo: '202405180004', nickname: '陈晨', productName: '摩卡 x1', amount: '¥38.00', status: 0, createTime: '05-18 10:20' },
  { orderNo: '202405180005', nickname: '刘一', productName: '焦糖玛奇朵 x1', amount: '¥35.00', status: 3, createTime: '05-18 10:19' }
])

const hotProducts = ref([
  { name: '生椰拿铁', sales: 532 },
  { name: '拿铁', sales: 412 },
  { name: '美式咖啡', sales: 398 },
  { name: '焦糖玛奇朵', sales: 286 },
  { name: '摩卡', sales: 245 }
])

const getStatusType = (status) => {
  const types = { 0: 'warning', 1: 'primary', 2: 'info', 3: 'success', 4: 'danger' }
  return types[status] || 'info'
}

const getStatusText = (status) => {
  const texts = { 0: '待支付', 1: '制作中', 2: '待取餐', 3: '已完成', 4: '已取消' }
  return texts[status] || '未知'
}

onMounted(() => {
  // 营业额统计图表
  const salesChart = echarts.init(salesChartRef.value)
  salesChart.setOption({
    tooltip: { trigger: 'axis' },
    legend: { data: ['本周', '上周'] },
    grid: { left: '3%', right: '4%', bottom: '3%', containLabel: true },
    xAxis: { type: 'category', data: ['05-12', '05-13', '05-14', '05-15', '05-16', '05-17', '05-18'] },
    yAxis: { type: 'value', axisLabel: { formatter: '{value}k' } },
    series: [
      { name: '本周', type: 'line', data: [2.5, 4.2, 5.8, 4.5, 6.2, 5.5, 6.6], smooth: true, itemStyle: { color: '#409eff' } },
      { name: '上周', type: 'line', data: [2.0, 3.5, 4.8, 3.8, 5.2, 4.8, 5.5], smooth: true, itemStyle: { color: '#909399' } }
    ]
  })

  // 订单来源占比图表
  const sourceChart = echarts.init(sourceChartRef.value)
  sourceChart.setOption({
    tooltip: { trigger: 'item', formatter: '{b}: {c}%' },
    legend: { orient: 'vertical', right: '5%', top: 'center' },
    series: [
      {
        type: 'pie',
        radius: ['40%', '70%'],
        center: ['40%', '50%'],
        data: [
          { value: 60, name: '小程序下单' },
          { value: 20, name: '门店自提' },
          { value: 15, name: '外卖配送' },
          { value: 5, name: '其他' }
        ],
        emphasis: { itemStyle: { shadowBlur: 10, shadowOffsetX: 0, shadowColor: 'rgba(0, 0, 0, 0.5)' } }
      }
    ]
  })

  window.addEventListener('resize', () => {
    salesChart.resize()
    sourceChart.resize()
  })
})
</script>

<style lang="scss" scoped>
.dashboard-container {
  .stat-row {
    margin-bottom: 20px;
  }
  
  .card-header {
    display: flex;
    justify-content: space-between;
    align-items: center;
  }
  
  .chart-container {
    height: 300px;
  }
  
  .hot-products {
    .hot-item {
      display: flex;
      align-items: center;
      padding: 10px 0;
      border-bottom: 1px solid #f0f0f0;
      
      &:last-child {
        border-bottom: none;
      }
      
      .hot-rank {
        width: 24px;
        height: 24px;
        border-radius: 4px;
        display: flex;
        align-items: center;
        justify-content: center;
        font-size: 12px;
        font-weight: bold;
        color: #fff;
        background: #909399;
        margin-right: 12px;
        
        &.rank-1 { background: #f56c6c; }
        &.rank-2 { background: #e6a23c; }
        &.rank-3 { background: #409eff; }
      }
      
      .hot-info {
        flex: 1;
        
        .hot-name {
          font-size: 14px;
          color: #303133;
        }
        
        .hot-sales {
          font-size: 12px;
          color: #909399;
          margin-top: 4px;
        }
      }
    }
  }
}
</style>