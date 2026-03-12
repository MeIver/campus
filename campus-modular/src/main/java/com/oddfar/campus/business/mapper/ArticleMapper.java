package com.oddfar.campus.business.mapper;

import com.oddfar.campus.common.core.BaseMapperX;
import com.oddfar.campus.common.core.LambdaQueryWrapperX;
import com.oddfar.campus.common.domain.PageResult;
import com.oddfar.campus.common.domain.entity.ArticleEntity;

public interface ArticleMapper extends BaseMapperX<ArticleEntity> {
    default PageResult<ArticleEntity> selectPage(ArticleEntity article) {
        return selectPage(new LambdaQueryWrapperX<ArticleEntity>()
                .likeIfPresent(ArticleEntity::getArticleTitle, article.getArticleTitle())
                .likeIfPresent(ArticleEntity::getAuthor, article.getAuthor())
                .eqIfPresent(ArticleEntity::getArticleType, article.getArticleType())
                .eqIfPresent(ArticleEntity::getStatus, article.getStatus())
                .betweenIfPresent(ArticleEntity::getCreateTime, article.getParams())
                .orderByDesc(ArticleEntity::getCreateTime)
        );
    }
}
