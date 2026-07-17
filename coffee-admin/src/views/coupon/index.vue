<template>
  <div class="page-container">
    <div class="search-form">
      <el-form :inline="true" :model="searchForm">
        <el-form-item label="优惠券名称">
          <el-input v-model="searchForm.keyword" placeholder="请输入优惠券名称" clearable />
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="handleSearch">搜索</el-button>
          <el-button @click="handleReset">重置</el-button>
          <el-button type="primary" @click="handleAdd">创建优惠券</el-button>
        </el-form-item>
      </el-form>
    </div>

    <div class="table-container">
      <el-table :data="tableData" v-loading="loading">
        <el-table-column prop="id" label="ID" width="80" />
        <el-table-column prop="name" label="优惠券名称" />
        <el-table-column prop="type" label="类型" width="100">
          <template #default="{ row }">
            <el-tag v-if="row.type === 1">满减</el-tag>
            <el-tag v-else-if="row.type === 2" type="success">折扣</el-tag>
            <el-tag v-else type="warning">无门槛</el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="value" label="优惠金额" width="100">
          <template #default="{ row }">
            <span v-if="row.type === 1">¥{{ row.value }}</span>
            <span v-else-if="row.type === 2">{{ row.value }}折</span>
            <span v-else>¥{{ row.value }}</span>
          </template>
        </el-table-column>
        <el-table-column prop="minAmount" label="最低消费" width="100">
          <template #default="{ row }">¥{{ row.minAmount }}</template>
        </el-table-column>
        <el-table-column prop="total" label="发放数量" width="100" />
        <el-table-column prop="used" label="已领取" width="80" />
        <el-table-column prop="status" label="状态" width="100">
          <template #default="{ row }">
            <el-tag :type="row.status === 1 ? 'success' : 'info'">{{ row.status === 1 ? '进行中' : row.status === 0 ? '未开始' : '已结束' }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="endTime" label="结束时间" width="160" />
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

    <el-dialog v-model="dialogVisible" title="创建优惠券" width="600px">
      <el-form ref="formRef" :model="form" :rules="rules" label-width="100px">
        <el-form-item label="优惠券名称" prop="name">
          <el-input v-model="form.name" placeholder="请输入优惠券名称" />
        </el-form-item>
        <el-form-item label="类型" prop="type">
          <el-radio-group v-model="form.type">
            <el-radio :label="1">满减</el-radio>
            <el-radio :label="2">折扣</el-radio>
            <el-radio :label="3">无门槛</el-radio>
          </el-radio-group>
        </el-form-item>
        <el-form-item label="优惠金额" prop="value">
          <el-input-number v-model="form.value" :min="0" :precision="2" />
        </el-form-item>
        <el-form-item v-if="form.type === 1" label="最低消费">
          <el-input-number v-model="form.minAmount" :min="0" :precision="2" />
        </el-form-item>
        <el-form-item label="发放数量" prop="total">
          <el-input-number v-model="form.total" :min="1" />
        </el-form-item>
        <el-form-item label="有效期">
          <el-date-picker v-model="form.dateRange" type="daterange" range-separator="至" start-placeholder="开始日期" end-placeholder="结束日期" />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" @click="handleSubmit">确定</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { ElMessage } from 'element-plus'

const loading = ref(false)
const tableData = ref([])
const dialogVisible = ref(false)
const formRef = ref()

const searchForm = ref({ keyword: '' })

const pagination = ref({
  pageNum: 1,
  pageSize: 10,
  total: 0
})

const form = ref({
  name: '',
  type: 1,
  value: 0,
  minAmount: 0,
  total: 100,
  dateRange: null
})

const rules = {
  name: [{ required: true, message: '请输入优惠券名称', trigger: 'blur' }],
  type: [{ required: true, message: '请选择类型', trigger: 'change' }],
  value: [{ required: true, message: '请输入优惠金额', trigger: 'blur' }],
  total: [{ required: true, message: '请输入发放数量', trigger: 'blur' }]
}

const loadData = async () => {
  loading.value = true
  try {
    tableData.value = [
      { id: 1, name: '新用户专享', type: 1, value: 5, minAmount: 20, total: 1000, used: 256, status: 1, endTime: '2024-12-31 23:59:59' },
      { id: 2, name: '会员日8折', type: 2, value: 8, minAmount: 0, total: 500, used: 128, status: 1, endTime: '2024-12-31 23:59:59' }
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

const handleAdd = () => {
  form.value = { name: '', type: 1, value: 0, minAmount: 0, total: 100, dateRange: null }
  dialogVisible.value = true
}

const handleSubmit = async () => {
  const valid = await formRef.value.validate().catch(() => false)
  if (!valid) return
  ElMessage.success('创建成功')
  dialogVisible.value = false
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