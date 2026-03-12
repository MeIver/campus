package com.oddfar.campus.common.domain.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.oddfar.campus.common.domain.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 评论实体类
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("comment")
public class CommentEntity extends BaseEntity {
    private static final long serialVersionUID = 1L;

    /**
     * 评论主键
     */
    @TableId(type = IdType.AUTO)
    private Long commentId;

    /**
     * 文章ID
     */
    private Long articleId;

    /**
     * 评论内容
     */
    private String content;

    /**
     * 评论者名称
     */
    private String commenterName;

    /**
     * 评论者邮箱
     */
    private String commenterEmail;

    /**
     * 父评论ID（用于回复）
     */
    private Long parentId;

    /**
     * 状态（0正常 1已删除）
     */
    private String status;

    /**
     * 备注
     */
    private String remark;

}
