package com.oddfar.campus.business.service.impl;

import com.oddfar.campus.business.mapper.CommentMapper;
import com.oddfar.campus.business.service.CommentService;
import com.oddfar.campus.common.domain.PageResult;
import com.oddfar.campus.common.domain.entity.CommentEntity;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

@Service
public class CommentServiceImpl implements CommentService {

    @Resource
    private CommentMapper commentMapper;

    @Override
    public PageResult<CommentEntity> page(CommentEntity comment) {
        return commentMapper.selectPage(comment);
    }

    @Override
    public List<CommentEntity> selectAll() {
        return commentMapper.selectList();
    }

    @Override
    public void deleteByIds(Long[] commentIds) {
        for (Long commentId : commentIds) {
            commentMapper.deleteById(commentId);
        }
    }
}
