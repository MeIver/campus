package com.oddfar.campus.framework.mapper;

import com.oddfar.campus.common.core.BaseMapperX;
import com.oddfar.campus.common.core.LambdaQueryWrapperX;
import com.oddfar.campus.common.domain.PageResult;
import com.oddfar.campus.common.domain.entity.ArticleEntity;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 文章Mapper接口
 */
@Mapper
public interface ArticleMapper extends BaseMapperX<ArticleEntity> {

    /**
     * 分页查询文章列表
     *
     * @param article 查询条件
     * @return 分页结果
     */
    default PageResult<ArticleEntity> selectPage(ArticleEntity article) {
        LambdaQueryWrapperX<ArticleEntity> lqw = new LambdaQueryWrapperX<>();
        lqw.likeIfPresent(ArticleEntity::getTitle, article.getTitle());
        lqw.likeIfPresent(ArticleEntity::getAuthor, article.getAuthor());
        lqw.eqIfPresent(ArticleEntity::getType, article.getType());
        lqw.eqIfPresent(ArticleEntity::getStatus, article.getStatus());
        lqw.betweenIfPresent(ArticleEntity::getCreateTime, article.getParams());
        lqw.orderByDesc(ArticleEntity::getCreateTime);
        return selectPage(lqw);
    }

    /**
     * 根据ID查询文章
     *
     * @param articleId 文章ID
     * @return 文章信息
     */
    default ArticleEntity selectByArticleId(Long articleId) {
        return selectOne(ArticleEntity::getArticleId, articleId);
    }

    /**
     * 查询文章列表（不分页）
     *
     * @param article 查询条件
     * @return 文章列表
     */
    default List<ArticleEntity> selectArticleList(ArticleEntity article) {
        LambdaQueryWrapperX<ArticleEntity> lqw = new LambdaQueryWrapperX<>();
        lqw.likeIfPresent(ArticleEntity::getTitle, article.getTitle());
        lqw.likeIfPresent(ArticleEntity::getAuthor, article.getAuthor());
        lqw.eqIfPresent(ArticleEntity::getType, article.getType());
        lqw.eqIfPresent(ArticleEntity::getStatus, article.getStatus());
        lqw.orderByDesc(ArticleEntity::getCreateTime);
        return selectList(lqw);
    }

}
