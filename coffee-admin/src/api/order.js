import request from '@/utils/request'

// 订单列表
export function getOrderList(params) {
  return request({
    url: '/order/admin/list',
    method: 'get',
    params
  })
}

// 订单详情
export function getOrderDetail(id) {
  return request({
    url: `/order/detail/${id}`,
    method: 'get'
  })
}

// 更新订单状态
export function updateOrderStatus(id, status) {
  return request({
    url: '/order/status',
    method: 'post',
    params: { id, status }
  })
}

// 导出订单
export function exportOrder(params) {
  return request({
    url: '/order/export',
    method: 'get',
    params,
    responseType: 'blob'
  })
}