package com.oddfar.campus.framework.service.impl;

import com.oddfar.campus.common.domain.PageResult;
import com.oddfar.campus.common.domain.entity.CommentEntity;
import com.oddfar.campus.framework.mapper.CommentMapper;
import com.oddfar.campus.framework.service.CommentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 评论Service实现类
 */
@Service
public class CommentServiceImpl implements CommentService {

    @Autowired
    private CommentMapper commentMapper;

    @Override
    public PageResult<CommentEntity> page(CommentEntity comment) {
        return commentMapper.selectPage(comment);
    }

    @Override
    public CommentEntity selectByCommentId(Long commentId) {
        return commentMapper.selectById(commentId);
    }

    @Override
    public List<CommentEntity> selectByArticleId(Long articleId) {
        return commentMapper.selectByArticleId(articleId);
    }

    @Override
    public List<CommentEntity> selectCommentList(CommentEntity comment) {
        return commentMapper.selectCommentList(comment);
    }

    @Override
    public int insertComment(CommentEntity comment) {
        return commentMapper.insert(comment);
    }

    @Override
    public int updateComment(CommentEntity comment) {
        return commentMapper.updateById(comment);
    }

    @Override
    public int deleteCommentByIds(Long[] commentIds) {
        int count = 0;
        for (Long commentId : commentIds) {
            count += commentMapper.deleteById(commentId);
        }
        return count;
    }

    @Override
    public int deleteCommentByArticleId(Long articleId) {
        List<CommentEntity> comments = commentMapper.selectByArticleId(articleId);
        int count = 0;
        for (CommentEntity comment : comments) {
            count += commentMapper.deleteById(comment.getCommentId());
        }
        return count;
    }

}
