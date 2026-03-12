package com.oddfar.campus.business.controller;

import com.oddfar.campus.business.service.CommentService;
import com.oddfar.campus.common.annotation.ApiResource;
import com.oddfar.campus.common.domain.PageResult;
import com.oddfar.campus.common.domain.R;
import com.oddfar.campus.common.domain.entity.CommentEntity;
import com.oddfar.campus.common.enums.ResBizTypeEnum;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;

@RestController
@RequestMapping("/business/comment")
@ApiResource(name = "评论管理", resBizType = ResBizTypeEnum.BUSINESS)
public class CommentController {

    @Resource
    private CommentService commentService;

    @GetMapping(value = "page", name = "评论管理-分页")
    @PreAuthorize("@ss.hasPermi('business:comment:list')")
    public R page(CommentEntity comment) {
        PageResult<CommentEntity> page = commentService.page(comment);
        return R.ok().put(page);
    }

    @GetMapping(value = "list", name = "评论管理-查询所有")
    @PreAuthorize("@ss.hasPermi('business:comment:list')")
    public R list() {
        List<CommentEntity> list = commentService.selectAll();
        return R.ok().put(list);
    }

    @DeleteMapping(value = "/{commentIds}", name = "评论管理-删除")
    @PreAuthorize("@ss.hasPermi('business:comment:remove')")
    public R remove(@PathVariable Long[] commentIds) {
        commentService.deleteByIds(commentIds);
        return R.ok();
    }
}
