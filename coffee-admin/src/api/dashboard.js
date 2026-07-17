import request from '@/utils/request'

// 获取统计数据
export function getStatistics() {
  return request({
    url: '/dashboard/statistics',
    method: 'get'
  })
}

// 获取营业额趋势
export function getSalesTrend(params) {
  return request({
    url: '/dashboard/sales-trend',
    method: 'get',
    params
  })
}

// 获取订单来源占比
export function getOrderSource() {
  return request({
    url: '/dashboard/order-source',
    method: 'get'
  })
}

// 获取热销商品TOP
export function getHotProducts() {
  return request({
    url: '/dashboard/hot-products',
    method: 'get'
  })
}

// 获取最近订单
export function getRecentOrders() {
  return request({
    url: '/dashboard/recent-orders',
    method: 'get'
  })
}

// 获取门店概览
export function getStoreOverview() {
  return request({
    url: '/dashboard/store-overview',
    method: 'get'
  })
}

// 获取会员增长趋势
export function getMemberGrowth() {
  return request({
    url: '/dashboard/member-growth',
    method: 'get'
  })
}