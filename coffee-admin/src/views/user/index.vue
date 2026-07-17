<template>
  <div class="page-container">
    <div class="search-form">
      <el-form :inline="true" :model="searchForm">
        <el-form-item label="用户名">
          <el-input v-model="searchForm.keyword" placeholder="请输入用户名" clearable />
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="handleSearch">搜索</el-button>
          <el-button @click="handleReset">重置</el-button>
        </el-form-item>
      </el-form>
    </div>

    <div class="table-container">
      <el-table :data="tableData" v-loading="loading">
        <el-table-column prop="id" label="ID" width="80" />
        <el-table-column prop="avatar" label="头像" width="80">
          <template #default="{ row }">
            <el-avatar :size="40" :src="row.avatar" />
          </template>
        </el-table-column>
        <el-table-column prop="nickname" label="昵称" />
        <el-table-column prop="phone" label="手机号" width="120" />
        <el-table-column prop="integral" label="积分" width="80" />
        <el-table-column prop="status" label="状态" width="100">
          <template #default="{ row }">
            <el-switch v-model="row.status" :active-value="0" :inactive-value="1" @change="handleStatusChange(row)" />
          </template>
        </el-table-column>
        <el-table-column prop="createTime" label="注册时间" width="160" />
        <el-table-column label="操作" width="150" fixed="right">
          <template #default="{ row }">
            <el-button type="primary" link @click="handleDetail(row)">详情</el-button>
            <el-button type="warning" link @click="handleIntegral(row)">积分</el-button>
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

    <el-dialog v-model="detailVisible" title="用户详情" width="600px">
      <el-descriptions :column="2" border>
        <el-descriptions-item label="ID">{{ detailData.id }}</el-descriptions-item>
        <el-descriptions-item label="会员ID">{{ detailData.memberId }}</el-descriptions-item>
        <el-descriptions-item label="昵称">{{ detailData.nickname }}</el-descriptions-item>
        <el-descriptions-item label="手机号">{{ detailData.phone }}</el-descriptions-item>
        <el-descriptions-item label="积分">{{ detailData.integral }}</el-descriptions-item>
        <el-descriptions-item label="注册时间">{{ detailData.createTime }}</el-descriptions-item>
      </el-descriptions>
    </el-dialog>

    <el-dialog v-model="integralVisible" title="积分管理" width="400px">
      <el-form :model="integralForm" label-width="80px">
        <el-form-item label="用户">
          <span>{{ integralForm.nickname }}</span>
        </el-form-item>
        <el-form-item label="当前积分">
          <span>{{ integralForm.integral }}</span>
        </el-form-item>
        <el-form-item label="调整积分">
          <el-input-number v-model="integralForm.change" />
        </el-form-item>
        <el-form-item label="原因">
          <el-input v-model="integralForm.description" placeholder="请输入原因" />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="integralVisible = false">取消</el-button>
        <el-button type="primary" @click="handleSubmitIntegral">确定</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { ElMessage } from 'element-plus'

const loading = ref(false)
const tableData = ref([])
const detailVisible = ref(false)
const detailData = ref({})
const integralVisible = ref(false)

const searchForm = ref({
  keyword: ''
})

const pagination = ref({
  pageNum: 1,
  pageSize: 10,
  total: 0
})

const integralForm = ref({
  id: null,
  nickname: '',
  integral: 0,
  change: 0,
  description: ''
})

const loadData = async () => {
  loading.value = true
  try {
    tableData.value = [
      { id: 1, nickname: 'Aylia', phone: '138****8888', integral: 2680, status: 0, createTime: '2024-01-01 10:00:00', memberId: 'M12345678', avatar: '' },
      { id: 2, nickname: '张小明', phone: '139****9999', integral: 1500, status: 0, createTime: '2024-02-15 14:30:00', memberId: 'M23456789', avatar: '' }
    ]
    pagination.value.total = 2
  } finally {
    loading.value = false
  }
}

const handleSearch = () => {
  pagination.value.pageNum = 1
  loadData()
}

const handleReset = () => {
  searchForm.value = { keyword: '' }
  handleSearch()
}

const handleStatusChange = (row) => {
  ElMessage.success('状态更新成功')
}

const handleDetail = (row) => {
  detailData.value = { ...row }
  detailVisible.value = true
}

const handleIntegral = (row) => {
  integralForm.value = {
    id: row.id,
    nickname: row.nickname,
    integral: row.integral,
    change: 0,
    description: ''
  }
  integralVisible.value = true
}

const handleSubmitIntegral = () => {
  ElMessage.success('积分调整成功')
  integralVisible.value = false
  loadData()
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