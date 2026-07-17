import request from '@/utils/request'

// 用户列表
export function getUserList(params) {
  return request({
    url: '/user/admin/list',
    method: 'get',
    params
  })
}

// 用户详情
export function getUserDetail(id) {
  return request({
    url: `/user/detail/${id}`,
    method: 'get'
  })
}

// 更新用户状态
export function updateUserStatus(id, status) {
  return request({
    url: '/user/status',
    method: 'post',
    params: { id, status }
  })
}

// 更新用户积分
export function updateUserIntegral(id, integral, description) {
  return request({
    url: '/user/integral',
    method: 'post',
    params: { id, integral, description }
  })
}