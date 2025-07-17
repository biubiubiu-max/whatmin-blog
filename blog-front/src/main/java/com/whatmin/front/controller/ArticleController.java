package com.whatmin.front.controller;


import com.whatmin.front.domain.vo.ArticlePreview;
import com.whatmin.front.service.impl.ArticleServiceImpl;
import com.whatmin.tools.commons.common.R;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/public/article")
public class ArticleController {

    private final ArticleServiceImpl articleService;

    public ArticleController(ArticleServiceImpl articleService) {
        this.articleService = articleService;
    }

    @GetMapping("/{shortUrl}")
    public R<ArticlePreview> viewOneArticle(@PathVariable String shortUrl) {
        ArticlePreview articleView = articleService.userViewArticle(shortUrl);
        return R.ok(articleView);
    }

    @GetMapping("/topViews")
    public R<List<ArticlePreview>> getArticleListByPage() {
        List<ArticlePreview> articleList = articleService.getArticleListTopViews();
        return R.ok(articleList);
    }
}
