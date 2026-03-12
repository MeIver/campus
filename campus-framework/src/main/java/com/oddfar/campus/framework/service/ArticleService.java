package com.oddfar.campus.framework.service;

import com.oddfar.campus.common.domain.PageResult;
import com.oddfar.campus.common.domain.entity.ArticleEntity;

import java.util.List;

/**
 * 文章Service接口
 */
public interface ArticleService {

    /**
     * 分页查询文章列表
     *
     * @param article 查询条件
     * @return 分页结果
     */
    PageResult<ArticleEntity> page(ArticleEntity article);

    /**
     * 根据ID查询文章
     *
     * @param articleId 文章ID
     * @return 文章信息
     */
    ArticleEntity selectByArticleId(Long articleId);

    /**
     * 查询文章列表
     *
     * @param article 查询条件
     * @return 文章列表
     */
    List<ArticleEntity> selectArticleList(ArticleEntity article);

    /**
     * 新增文章
     *
     * @param article 文章信息
     * @return 结果
     */
    int insertArticle(ArticleEntity article);

    /**
     * 修改文章
     *
     * @param article 文章信息
     * @return 结果
     */
    int updateArticle(ArticleEntity article);

    /**
     * 删除文章
     *
     * @param articleIds 文章ID数组
     * @return 结果
     */
    int deleteArticleByIds(Long[] articleIds);

    /**
     * 修改文章状态
     *
     * @param article 文章信息
     * @return 结果
     */
    int updateArticleStatus(ArticleEntity article);

}
