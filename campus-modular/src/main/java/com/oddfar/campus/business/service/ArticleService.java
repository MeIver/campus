package com.oddfar.campus.business.service;

import com.oddfar.campus.common.domain.PageResult;
import com.oddfar.campus.common.domain.entity.ArticleEntity;
import com.oddfar.campus.common.domain.entity.CommentEntity;

import java.util.List;

public interface ArticleService {
    
    PageResult<ArticleEntity> page(ArticleEntity article);

    ArticleEntity selectById(Long articleId);

    int insert(ArticleEntity article);

    int update(ArticleEntity article);

    void deleteByIds(Long[] articleIds);

    List<CommentEntity> selectCommentsByArticleId(Long articleId);
}
