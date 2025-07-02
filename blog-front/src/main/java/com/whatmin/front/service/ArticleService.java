package com.whatmin.front.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.whatmin.front.domain.entity.Article;
import com.whatmin.front.domain.vo.ArticlePreview;
import com.whatmin.front.domain.vo.ArticleShortLinks;
import com.whatmin.front.domain.vo.ArticleView;

import java.util.List;


public interface ArticleService extends IService<Article> {
    List<ArticlePreview> getArticleListByPage(Integer page, Integer pageSize);

    List<ArticleShortLinks> getArticleListByShortLinks();

    ArticleView userViewArticle(String shortUrl);
}
