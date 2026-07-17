import request from '@/utils/request'

// 门店列表
export function getStoreList(params) {
  return request({
    url: '/store/admin/list',
    method: 'get',
    params
  })
}

// 门店详情
export function getStoreDetail(id) {
  return request({
    url: `/store/detail/${id}`,
    method: 'get'
  })
}

// 新增门店
export function addStore(data) {
  return request({
    url: '/store/add',
    method: 'post',
    data
  })
}

// 编辑门店
export function updateStore(data) {
  return request({
    url: '/store/update',
    method: 'post',
    data
  })
}

// 删除门店
export function deleteStore(id) {
  return request({
    url: `/store/delete/${id}`,
    method: 'post'
  })
}

// 更新门店状态
export function updateStoreStatus(id, status) {
  return request({
    url: '/store/status',
    method: 'post',
    params: { id, status }
  })
}