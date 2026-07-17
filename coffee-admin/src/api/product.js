import request from '@/utils/request'

// 商品列表
export function getProductList(params) {
  return request({
    url: '/product/list',
    method: 'get',
    params
  })
}

// 商品详情
export function getProductDetail(id) {
  return request({
    url: `/product/detail/${id}`,
    method: 'get'
  })
}

// 新增商品
export function addProduct(data) {
  return request({
    url: '/product/add',
    method: 'post',
    data
  })
}

// 编辑商品
export function updateProduct(data) {
  return request({
    url: '/product/update',
    method: 'post',
    data
  })
}

// 删除商品
export function deleteProduct(id) {
  return request({
    url: `/product/delete/${id}`,
    method: 'post'
  })
}

// 商品上下架
export function updateProductStatus(id, status) {
  return request({
    url: '/product/status',
    method: 'post',
    params: { id, status }
  })
}