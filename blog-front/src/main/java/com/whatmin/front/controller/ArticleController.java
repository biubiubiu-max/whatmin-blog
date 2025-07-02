package com.whatmin.front.controller;


import com.whatmin.front.domain.vo.ArticlePreview;
import com.whatmin.front.domain.vo.ArticleShortLinks;
import com.whatmin.front.domain.vo.ArticleView;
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

    /**
     * 读取文章短链
     * @return R<List<ArticleShortLinks>>
     */
    @GetMapping("/shortLinks")
    public R<List<ArticleShortLinks>> getArticleListByShortLinks() {
        List<ArticleShortLinks> articleList = articleService.getArticleListByShortLinks();
        return R.ok(articleList);
    }

    @GetMapping("/{shortUrl}")
    public R<ArticleView> viewOneArticle(@PathVariable String shortUrl) {
        ArticleView articleView = articleService.userViewArticle(shortUrl);
        return R.ok(articleView);
    }


    @GetMapping("/all")
    public R<List<ArticlePreview>> getArticleListByPage(@RequestParam Integer page, @RequestParam Integer pageSize) {
        List<ArticlePreview> articleList = articleService.getArticleListByPage(page, pageSize);
        return R.ok(articleList);
    }
}
