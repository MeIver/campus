package com.oddfar.campus.common.domain.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.oddfar.campus.common.domain.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 文章实体类
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("article")
public class ArticleEntity extends BaseEntity {
    private static final long serialVersionUID = 1L;

    /**
     * 文章主键
     */
    @TableId(type = IdType.AUTO)
    private Long articleId;

    /**
     * 文章标题
     */
    private String title;

    /**
     * 文章摘要
     */
    private String summary;

    /**
     * 文章内容
     */
    private String content;

    /**
     * 文章类型（0普通文章 1通知公告 2新闻动态）
     */
    private String type;

    /**
     * 状态（0草稿 1已发布 2已下架）
     */
    private String status;

    /**
     * 作者
     */
    private String author;

    /**
     * 阅读数
     */
    private Long viewCount;

    /**
     * 点赞数
     */
    private Long likeCount;

    /**
     * 备注
     */
    private String remark;

}
