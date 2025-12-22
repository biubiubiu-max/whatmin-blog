package com.whatmin.front.controller;


import com.whatmin.front.domain.vo.ArticlePreview;
import com.whatmin.front.service.impl.ArticleServiceImpl;
import com.whatmin.tools.commons.common.R;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 文章公开接口
 *
 * 提供文章详情与热门文章列表的查询接口。
 * 基础路径：/public/article
 */
@RestController
@RequestMapping("/public/article")
public class ArticleController {

    private final ArticleServiceImpl articleService;

    public ArticleController(ArticleServiceImpl articleService) {
        this.articleService = articleService;
    }

    /**
     * 根据文章短链获取文章详情
     *
     * @param shortUrl 文章短链接
     * @return 统一响应体，包含文章详情视图
     */
    @GetMapping("/{shortUrl}")
    public R<ArticlePreview> viewOneArticle(@PathVariable String shortUrl) {
        ArticlePreview articleView = articleService.userViewArticle(shortUrl);
        return R.ok(articleView);
    }

    /**
     * 获取浏览量最高的文章列表（Top10）
     *
     * @return 统一响应体，包含文章预览列表
     */
    @GetMapping("/topViews")
    public R<List<ArticlePreview>> getArticleListByPage() {
        List<ArticlePreview> articleList = articleService.getArticleListTopViews();
        return R.ok(articleList);
    }
}
