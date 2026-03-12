import request from '@/utils/request'

export function listArticle(query) {
  return request({
    url: '/business/article/page',
    method: 'get',
    params: query
  })
}

export function getArticle(articleId) {
  return request({
    url: '/business/article/' + articleId,
    method: 'get'
  })
}

export function addArticle(data) {
  return request({
    url: '/business/article',
    method: 'post',
    data: data
  })
}

export function updateArticle(data) {
  return request({
    url: '/business/article',
    method: 'put',
    data: data
  })
}

export function delArticle(articleId) {
  return request({
    url: '/business/article/' + articleId,
    method: 'delete'
  })
}

export function getArticleComments(articleId) {
  return request({
    url: '/business/article/comments/' + articleId,
    method: 'get'
  })
}
