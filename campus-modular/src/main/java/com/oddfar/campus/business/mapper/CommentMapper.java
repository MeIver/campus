package com.oddfar.campus.business.mapper;

import com.oddfar.campus.common.core.BaseMapperX;
import com.oddfar.campus.common.core.LambdaQueryWrapperX;
import com.oddfar.campus.common.domain.PageResult;
import com.oddfar.campus.common.domain.entity.CommentEntity;

import java.util.List;

public interface CommentMapper extends BaseMapperX<CommentEntity> {
    default PageResult<CommentEntity> selectPage(CommentEntity comment) {
        return selectPage(new LambdaQueryWrapperX<CommentEntity>()
                .eqIfPresent(CommentEntity::getArticleId, comment.getArticleId())
                .likeIfPresent(CommentEntity::getCommentUser, comment.getCommentUser())
                .orderByDesc(CommentEntity::getCreateTime)
        );
    }

    default List<CommentEntity> selectByArticleId(Long articleId) {
        return selectList(new LambdaQueryWrapperX<CommentEntity>()
                .eq(CommentEntity::getArticleId, articleId)
                .orderByDesc(CommentEntity::getCreateTime)
        );
    }
}
