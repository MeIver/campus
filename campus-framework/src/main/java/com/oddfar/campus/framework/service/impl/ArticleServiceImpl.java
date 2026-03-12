package com.oddfar.campus.framework.service.impl;

import com.oddfar.campus.common.domain.PageResult;
import com.oddfar.campus.common.domain.entity.ArticleEntity;
import com.oddfar.campus.framework.mapper.ArticleMapper;
import com.oddfar.campus.framework.service.ArticleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 文章Service实现类
 */
@Service
public class ArticleServiceImpl implements ArticleService {

    @Autowired
    private ArticleMapper articleMapper;

    @Override
    public PageResult<ArticleEntity> page(ArticleEntity article) {
        return articleMapper.selectPage(article);
    }

    @Override
    public ArticleEntity selectByArticleId(Long articleId) {
        return articleMapper.selectByArticleId(articleId);
    }

    @Override
    public List<ArticleEntity> selectArticleList(ArticleEntity article) {
        return articleMapper.selectArticleList(article);
    }

    @Override
    public int insertArticle(ArticleEntity article) {
        return articleMapper.insert(article);
    }

    @Override
    public int updateArticle(ArticleEntity article) {
        return articleMapper.updateById(article);
    }

    @Override
    public int deleteArticleByIds(Long[] articleIds) {
        int count = 0;
        for (Long articleId : articleIds) {
            count += articleMapper.deleteById(articleId);
        }
        return count;
    }

    @Override
    public int updateArticleStatus(ArticleEntity article) {
        return articleMapper.updateById(article);
    }

}
