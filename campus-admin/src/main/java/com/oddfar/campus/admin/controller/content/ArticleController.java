package com.oddfar.campus.admin.controller.content;

import com.oddfar.campus.common.annotation.ApiResource;
import com.oddfar.campus.common.domain.PageResult;
import com.oddfar.campus.common.domain.R;
import com.oddfar.campus.common.domain.entity.ArticleEntity;
import com.oddfar.campus.common.domain.entity.CommentEntity;
import com.oddfar.campus.common.enums.ResBizTypeEnum;
import com.oddfar.campus.framework.service.ArticleService;
import com.oddfar.campus.framework.service.CommentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 文章管理
 */
@RestController
@RequestMapping("/content/article")
@ApiResource(name = "文章管理", resBizType = ResBizTypeEnum.SYSTEM)
public class ArticleController {

    @Autowired
    private ArticleService articleService;

    @Autowired
    private CommentService commentService;

    /**
     * 分页查询文章列表
     */
    @GetMapping("/list")
    @PreAuthorize("@ss.hasPermi('content:article:list')")
    public R page(ArticleEntity article) {
        PageResult<ArticleEntity> page = articleService.page(article);
        return R.ok().put(page);
    }

    /**
     * 根据ID查询文章详情
     */
    @GetMapping({"/{articleId}", "/"})
    @PreAuthorize("@ss.hasPermi('content:article:query')")
    public R getInfo(@PathVariable(value = "articleId", required = false) Long articleId) {
        R res = R.ok();
        if (articleId != null) {
            ArticleEntity article = articleService.selectByArticleId(articleId);
            res.put("data", article);
        }
        return res;
    }

    /**
     * 新增文章
     */
    @PostMapping
    @PreAuthorize("@ss.hasPermi('content:article:add')")
    public R add(@Validated @RequestBody ArticleEntity article) {
        article.setViewCount(0L);
        article.setLikeCount(0L);
        articleService.insertArticle(article);
        return R.ok();
    }

    /**
     * 修改文章
     */
    @PutMapping
    @PreAuthorize("@ss.hasPermi('content:article:edit')")
    public R update(@Validated @RequestBody ArticleEntity article) {
        articleService.updateArticle(article);
        return R.ok();
    }

    /**
     * 删除文章
     */
    @DeleteMapping("/{articleIds}")
    @PreAuthorize("@ss.hasPermi('content:article:remove')")
    public R remove(@PathVariable Long[] articleIds) {
        // 删除文章时同时删除关联的评论
        for (Long articleId : articleIds) {
            commentService.deleteCommentByArticleId(articleId);
        }
        return R.ok(articleService.deleteArticleByIds(articleIds));
    }

    /**
     * 修改文章状态
     */
    @PutMapping("/changeStatus")
    @PreAuthorize("@ss.hasPermi('content:article:edit')")
    public R changeStatus(@RequestBody ArticleEntity article) {
        articleService.updateArticleStatus(article);
        return R.ok();
    }

    /**
     * 查询文章的所有评论
     */
    @GetMapping("/comments/{articleId}")
    @PreAuthorize("@ss.hasPermi('content:article:query')")
    public R getCommentsByArticleId(@PathVariable Long articleId) {
        List<CommentEntity> comments = commentService.selectByArticleId(articleId);
        return R.ok().put("data", comments);
    }

}
