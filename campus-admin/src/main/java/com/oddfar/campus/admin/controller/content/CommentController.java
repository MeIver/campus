package com.oddfar.campus.admin.controller.content;

import com.oddfar.campus.common.annotation.ApiResource;
import com.oddfar.campus.common.domain.PageResult;
import com.oddfar.campus.common.domain.R;
import com.oddfar.campus.common.domain.entity.CommentEntity;
import com.oddfar.campus.common.enums.ResBizTypeEnum;
import com.oddfar.campus.framework.service.CommentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 评论管理
 */
@RestController
@RequestMapping("/content/comment")
@ApiResource(name = "评论管理", resBizType = ResBizTypeEnum.SYSTEM)
public class CommentController {

    @Autowired
    private CommentService commentService;

    /**
     * 分页查询评论列表
     */
    @GetMapping("/list")
    @PreAuthorize("@ss.hasPermi('content:comment:list')")
    public R page(CommentEntity comment) {
        PageResult<CommentEntity> page = commentService.page(comment);
        return R.ok().put(page);
    }

    /**
     * 查询所有评论列表
     */
    @GetMapping("/all")
    @PreAuthorize("@ss.hasPermi('content:comment:list')")
    public R all(CommentEntity comment) {
        List<CommentEntity> list = commentService.selectCommentList(comment);
        return R.ok().put("data", list);
    }

    /**
     * 根据ID查询评论详情
     */
    @GetMapping({"/{commentId}", "/"})
    @PreAuthorize("@ss.hasPermi('content:comment:query')")
    public R getInfo(@PathVariable(value = "commentId", required = false) Long commentId) {
        R res = R.ok();
        if (commentId != null) {
            CommentEntity comment = commentService.selectByCommentId(commentId);
            res.put("data", comment);
        }
        return res;
    }

    /**
     * 新增评论
     */
    @PostMapping
    @PreAuthorize("@ss.hasPermi('content:comment:add')")
    public R add(@Validated @RequestBody CommentEntity comment) {
        commentService.insertComment(comment);
        return R.ok();
    }

    /**
     * 修改评论
     */
    @PutMapping
    @PreAuthorize("@ss.hasPermi('content:comment:edit')")
    public R update(@Validated @RequestBody CommentEntity comment) {
        commentService.updateComment(comment);
        return R.ok();
    }

    /**
     * 删除评论
     */
    @DeleteMapping("/{commentIds}")
    @PreAuthorize("@ss.hasPermi('content:comment:remove')")
    public R remove(@PathVariable Long[] commentIds) {
        return R.ok(commentService.deleteCommentByIds(commentIds));
    }

}
