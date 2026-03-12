package com.oddfar.campus.framework.mapper;

import com.oddfar.campus.common.core.BaseMapperX;
import com.oddfar.campus.common.core.LambdaQueryWrapperX;
import com.oddfar.campus.common.domain.PageResult;
import com.oddfar.campus.common.domain.entity.CommentEntity;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 评论Mapper接口
 */
@Mapper
public interface CommentMapper extends BaseMapperX<CommentEntity> {

    /**
     * 分页查询评论列表
     *
     * @param comment 查询条件
     * @return 分页结果
     */
    default PageResult<CommentEntity> selectPage(CommentEntity comment) {
        LambdaQueryWrapperX<CommentEntity> lqw = new LambdaQueryWrapperX<>();
        lqw.eqIfPresent(CommentEntity::getArticleId, comment.getArticleId());
        lqw.likeIfPresent(CommentEntity::getCommenterName, comment.getCommenterName());
        lqw.eqIfPresent(CommentEntity::getStatus, comment.getStatus());
        lqw.orderByDesc(CommentEntity::getCreateTime);
        return selectPage(lqw);
    }

    /**
     * 根据文章ID查询评论列表
     *
     * @param articleId 文章ID
     * @return 评论列表
     */
    default List<CommentEntity> selectByArticleId(Long articleId) {
        LambdaQueryWrapperX<CommentEntity> lqw = new LambdaQueryWrapperX<>();
        lqw.eq(CommentEntity::getArticleId, articleId);
        lqw.eq(CommentEntity::getStatus, "0");
        lqw.orderByDesc(CommentEntity::getCreateTime);
        return selectList(lqw);
    }

    /**
     * 查询所有评论列表
     *
     * @param comment 查询条件
     * @return 评论列表
     */
    default List<CommentEntity> selectCommentList(CommentEntity comment) {
        LambdaQueryWrapperX<CommentEntity> lqw = new LambdaQueryWrapperX<>();
        lqw.eqIfPresent(CommentEntity::getArticleId, comment.getArticleId());
        lqw.likeIfPresent(CommentEntity::getCommenterName, comment.getCommenterName());
        lqw.eqIfPresent(CommentEntity::getStatus, comment.getStatus());
        lqw.orderByDesc(CommentEntity::getCreateTime);
        return selectList(lqw);
    }

}
