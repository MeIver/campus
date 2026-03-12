package com.oddfar.campus.business.service.impl;

import com.oddfar.campus.business.mapper.ArticleMapper;
import com.oddfar.campus.business.mapper.CommentMapper;
import com.oddfar.campus.business.service.ArticleService;
import com.oddfar.campus.common.domain.PageResult;
import com.oddfar.campus.common.domain.entity.ArticleEntity;
import com.oddfar.campus.common.domain.entity.CommentEntity;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

@Service
public class ArticleServiceImpl implements ArticleService {

    @Resource
    private ArticleMapper articleMapper;

    @Resource
    private CommentMapper commentMapper;

    @Override
    public PageResult<ArticleEntity> page(ArticleEntity article) {
        return articleMapper.selectPage(article);
    }

    @Override
    public ArticleEntity selectById(Long articleId) {
        return articleMapper.selectById(articleId);
    }

    @Override
    public int insert(ArticleEntity article) {
        return articleMapper.insert(article);
    }

    @Override
    public int update(ArticleEntity article) {
        return articleMapper.updateById(article);
    }

    @Override
    public void deleteByIds(Long[] articleIds) {
        for (Long articleId : articleIds) {
            articleMapper.deleteById(articleId);
        }
    }

    @Override
    public List<CommentEntity> selectCommentsByArticleId(Long articleId) {
        return commentMapper.selectByArticleId(articleId);
    }
}
