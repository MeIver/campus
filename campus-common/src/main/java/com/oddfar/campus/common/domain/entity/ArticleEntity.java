package com.oddfar.campus.common.domain.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.oddfar.campus.common.domain.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;

@Data
@EqualsAndHashCode(callSuper = true)
@TableName("article")
public class ArticleEntity extends BaseEntity {
    private static final long serialVersionUID = 1L;

    @TableId("article_id")
    private Long articleId;

    @NotBlank(message = "文章标题不能为空")
    @Size(min = 0, max = 200, message = "文章标题不能超过200个字符")
    private String articleTitle;

    @Size(min = 0, max = 100, message = "作者不能超过100个字符")
    private String author;

    @Size(min = 0, max = 50, message = "文章类型不能超过50个字符")
    private String articleType;

    private String status;

    private String content;

    private String remark;
}
