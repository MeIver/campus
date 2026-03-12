package com.oddfar.campus.business.service;

import com.oddfar.campus.common.domain.PageResult;
import com.oddfar.campus.common.domain.entity.CommentEntity;

import java.util.List;

public interface CommentService {
    
    PageResult<CommentEntity> page(CommentEntity comment);

    List<CommentEntity> selectAll();

    void deleteByIds(Long[] commentIds);
}
