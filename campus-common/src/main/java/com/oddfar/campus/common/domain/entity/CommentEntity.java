package com.oddfar.campus.common.domain.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.oddfar.campus.common.domain.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

@Data
@EqualsAndHashCode(callSuper = true)
@TableName("comment")
public class CommentEntity extends BaseEntity {
    private static final long serialVersionUID = 1L;

    @TableId("comment_id")
    private Long commentId;

    @NotNull(message = "文章ID不能为空")
    private Long articleId;

    @NotBlank(message = "评论内容不能为空")
    @Size(min = 0, max = 1000, message = "评论内容不能超过1000个字符")
    private String content;

    @Size(min = 0, max = 100, message = "评论人不能超过100个字符")
    private String commentUser;
}
