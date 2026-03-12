package com.oddfar.campus.framework.service;

import com.oddfar.campus.common.domain.PageResult;
import com.oddfar.campus.common.domain.entity.CommentEntity;

import java.util.List;

/**
 * 评论Service接口
 */
public interface CommentService {

    /**
     * 分页查询评论列表
     *
     * @param comment 查询条件
     * @return 分页结果
     */
    PageResult<CommentEntity> page(CommentEntity comment);

    /**
     * 根据评论ID查询评论
     *
     * @param commentId 评论ID
     * @return 评论信息
     */
    CommentEntity selectByCommentId(Long commentId);

    /**
     * 根据文章ID查询评论列表
     *
     * @param articleId 文章ID
     * @return 评论列表
     */
    List<CommentEntity> selectByArticleId(Long articleId);

    /**
     * 查询所有评论列表
     *
     * @param comment 查询条件
     * @return 评论列表
     */
    List<CommentEntity> selectCommentList(CommentEntity comment);

    /**
     * 新增评论
     *
     * @param comment 评论信息
     * @return 结果
     */
    int insertComment(CommentEntity comment);

    /**
     * 修改评论
     *
     * @param comment 评论信息
     * @return 结果
     */
    int updateComment(CommentEntity comment);

    /**
     * 删除评论
     *
     * @param commentIds 评论ID数组
     * @return 结果
     */
    int deleteCommentByIds(Long[] commentIds);

    /**
     * 根据文章ID删除评论
     *
     * @param articleId 文章ID
     * @return 结果
     */
    int deleteCommentByArticleId(Long articleId);

}
