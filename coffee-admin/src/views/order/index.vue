<template>
  <div class="page-container">
    <div class="search-form">
      <el-form :inline="true" :model="searchForm">
        <el-form-item label="订单号">
          <el-input v-model="searchForm.orderNo" placeholder="请输入订单号" clearable />
        </el-form-item>
        <el-form-item label="状态">
          <el-select v-model="searchForm.status" placeholder="请选择状态" clearable>
            <el-option label="待支付" :value="0" />
            <el-option label="制作中" :value="1" />
            <el-option label="待取餐" :value="2" />
            <el-option label="已完成" :value="3" />
            <el-option label="已取消" :value="4" />
          </el-select>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="handleSearch">搜索</el-button>
          <el-button @click="handleReset">重置</el-button>
          <el-button type="success" @click="handleExport">导出</el-button>
        </el-form-item>
      </el-form>
    </div>

    <div class="table-container">
      <el-table :data="tableData" v-loading="loading">
        <el-table-column prop="orderNo" label="订单号" width="160" />
        <el-table-column prop="nickname" label="会员" width="100" />
        <el-table-column prop="productName" label="商品" />
        <el-table-column prop="amount" label="金额" width="100">
          <template #default="{ row }">¥{{ row.amount }}</template>
        </el-table-column>
        <el-table-column prop="status" label="状态" width="100">
          <template #default="{ row }">
            <el-tag :type="getStatusType(row.status)">{{ getStatusText(row.status) }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="createTime" label="下单时间" width="160" />
        <el-table-column label="操作" width="200" fixed="right">
          <template #default="{ row }">
            <el-button v-if="row.status === 1" type="success" link @click="handleComplete(row)">制作完成</el-button>
            <el-button v-if="row.status === 2" type="warning" link @click="handlePickup(row)">已取餐</el-button>
            <el-button v-if="row.status === 0" type="danger" link @click="handleRefund(row)">退款</el-button>
            <el-button type="primary" link @click="handleDetail(row)">详情</el-button>
          </template>
        </el-table-column>
      </el-table>

      <div class="pagination">
        <el-pagination
          v-model:current-page="pagination.pageNum"
          v-model:page-size="pagination.pageSize"
          :total="pagination.total"
          :page-sizes="[10, 20, 50]"
          layout="total, sizes, prev, pager, next"
          @size-change="handleSizeChange"
          @current-change="handleCurrentChange"
        />
      </div>
    </div>

    <el-dialog v-model="detailVisible" title="订单详情" width="600px">
      <el-descriptions :column="2" border>
        <el-descriptions-item label="订单号">{{ detailData.orderNo }}</el-descriptions-item>
        <el-descriptions-item label="状态">
          <el-tag :type="getStatusType(detailData.status)">{{ getStatusText(detailData.status) }}</el-tag>
        </el-descriptions-item>
        <el-descriptions-item label="会员">{{ detailData.nickname }}</el-descriptions-item>
        <el-descriptions-item label="金额">¥{{ detailData.amount }}</el-descriptions-item>
        <el-descriptions-item label="下单时间">{{ detailData.createTime }}</el-descriptions-item>
        <el-descriptions-item label="门店">{{ detailData.storeName }}</el-descriptions-item>
      </el-descriptions>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'

const loading = ref(false)
const tableData = ref([])
const detailVisible = ref(false)
const detailData = ref({})

const searchForm = ref({
  orderNo: '',
  status: null
})

const pagination = ref({
  pageNum: 1,
  pageSize: 10,
  total: 0
})

const getStatusType = (status) => {
  const types = { 0: 'warning', 1: 'primary', 2: 'info', 3: 'success', 4: 'danger' }
  return types[status] || 'info'
}

const getStatusText = (status) => {
  const texts = { 0: '待支付', 1: '制作中', 2: '待取餐', 3: '已完成', 4: '已取消' }
  return texts[status] || '未知'
}

const loadData = async () => {
  loading.value = true
  try {
    tableData.value = [
      { id: 1, orderNo: '202405180001', nickname: '张小明', productName: '拿铁 x1', amount: '32.00', status: 3, createTime: '2024-05-18 10:23:00', storeName: '国贸店' },
      { id: 2, orderNo: '202405180002', nickname: '李思思', productName: '美式咖啡 x1', amount: '24.00', status: 1, createTime: '2024-05-18 10:22:00', storeName: '国贸店' },
      { id: 3, orderNo: '202405180003', nickname: '王大海', productName: '生椰拿铁 x1', amount: '36.00', status: 3, createTime: '2024-05-18 10:21:00', storeName: '静安寺店' }
    ]
    pagination.value.total = 3
  } finally {
    loading.value = false
  }
}

const handleSearch = () => {
  pagination.value.pageNum = 1
  loadData()
}

const handleReset = () => {
  searchForm.value = { orderNo: '', status: null }
  handleSearch()
}

const handleExport = () => {
  ElMessage.success('导出成功')
}

const handleComplete = (row) => {
  ElMessageBox.confirm('确定该订单已制作完成？', '提示', { type: 'warning' })
    .then(() => {
      row.status = 2
      ElMessage.success('操作成功')
    })
    .catch(() => {})
}

const handlePickup = (row) => {
  ElMessageBox.confirm('确定该订单已取餐？', '提示', { type: 'warning' })
    .then(() => {
      row.status = 3
      ElMessage.success('操作成功')
    })
    .catch(() => {})
}

const handleRefund = (row) => {
  ElMessageBox.confirm('确定要退款吗？', '提示', { type: 'warning' })
    .then(() => {
      row.status = 4
      ElMessage.success('退款成功')
    })
    .catch(() => {})
}

const handleDetail = (row) => {
  detailData.value = { ...row }
  detailVisible.value = true
}

const handleSizeChange = (val) => {
  pagination.value.pageSize = val
  loadData()
}

const handleCurrentChange = (val) => {
  pagination.value.pageNum = val
  loadData()
}

onMounted(() => {
  loadData()
})
</script>