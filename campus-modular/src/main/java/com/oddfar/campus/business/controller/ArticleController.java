package com.oddfar.campus.business.controller;

import com.oddfar.campus.business.service.ArticleService;
import com.oddfar.campus.common.annotation.ApiResource;
import com.oddfar.campus.common.domain.PageResult;
import com.oddfar.campus.common.domain.R;
import com.oddfar.campus.common.domain.entity.ArticleEntity;
import com.oddfar.campus.common.domain.entity.CommentEntity;
import com.oddfar.campus.common.enums.ResBizTypeEnum;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;

@RestController
@RequestMapping("/business/article")
@ApiResource(name = "文章管理", resBizType = ResBizTypeEnum.BUSINESS)
public class ArticleController {

    @Resource
    private ArticleService articleService;

    @GetMapping(value = "page", name = "文章管理-分页")
    @PreAuthorize("@ss.hasPermi('business:article:list')")
    public R page(ArticleEntity article) {
        PageResult<ArticleEntity> page = articleService.page(article);
        return R.ok().put(page);
    }

    @GetMapping(value = "{id}", name = "文章管理-查询详情")
    @PreAuthorize("@ss.hasPermi('business:article:query')")
    public R getInfo(@PathVariable("id") Long id) {
        ArticleEntity entity = articleService.selectById(id);
        return R.ok().put(entity);
    }

    @PostMapping(name = "文章管理-新增")
    @PreAuthorize("@ss.hasPermi('business:article:add')")
    public R add(@Validated @RequestBody ArticleEntity article) {
        return R.ok(articleService.insert(article));
    }

    @PutMapping(name = "文章管理-修改")
    @PreAuthorize("@ss.hasPermi('business:article:edit')")
    public R edit(@Validated @RequestBody ArticleEntity article) {
        return R.ok(articleService.update(article));
    }

    @DeleteMapping(value = "/{articleIds}", name = "文章管理-删除")
    @PreAuthorize("@ss.hasPermi('business:article:remove')")
    public R remove(@PathVariable Long[] articleIds) {
        articleService.deleteByIds(articleIds);
        return R.ok();
    }

    @GetMapping(value = "comments/{articleId}", name = "文章管理-查询评论")
    @PreAuthorize("@ss.hasPermi('business:article:list')")
    public R getComments(@PathVariable("articleId") Long articleId) {
        List<CommentEntity> comments = articleService.selectCommentsByArticleId(articleId);
        return R.ok().put(comments);
    }
}
