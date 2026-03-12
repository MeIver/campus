import request from '@/utils/request'

export function listComment(query) {
  return request({
    url: '/business/comment/page',
    method: 'get',
    params: query
  })
}

export function listAllComment() {
  return request({
    url: '/business/comment/list',
    method: 'get'
  })
}

export function delComment(commentId) {
  return request({
    url: '/business/comment/' + commentId,
    method: 'delete'
  })
}
