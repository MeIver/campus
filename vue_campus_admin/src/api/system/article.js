import request from '@/utils/request'

export function listArticle(query) {
  return request({
    url: '/system/article/list',
    method: 'get',
    params: query
  })
}

export function getArticle(articleId) {
  return request({
    url: '/system/article/' + articleId,
    method: 'get'
  })
}

export function addArticle(data) {
  return request({
    url: '/system/article',
    method: 'post',
    data: data
  })
}

export function updateArticle(data) {
  return request({
    url: '/system/article',
    method: 'put',
    data: data
  })
}

export function delArticle(articleId) {
  return request({
    url: '/system/article/' + articleId,
    method: 'delete'
  })
}

export function listArticleComment(articleId) {
  return request({
    url: '/system/article/comment/' + articleId,
    method: 'get'
  })
}
