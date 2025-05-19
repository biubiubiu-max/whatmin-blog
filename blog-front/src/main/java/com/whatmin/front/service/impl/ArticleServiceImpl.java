package com.whatmin.front.service.impl;


import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.whatmin.front.domain.entity.Article;
import com.whatmin.front.domain.entity.Category;
import com.whatmin.front.domain.entity.User;
import com.whatmin.front.domain.vo.ArticlePreview;
import com.whatmin.front.mapper.ArticleMapper;
import com.whatmin.front.service.ArticleService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;


@Slf4j
@Service
public class ArticleServiceImpl extends ServiceImpl<ArticleMapper, Article> implements ArticleService {
    private final UserServiceImpl userService;
    private final CategoryServiceImpl categoryService;
    private final TagServiceImpl tagService;

    public ArticleServiceImpl(UserServiceImpl userService, CategoryServiceImpl categoryService, TagServiceImpl tagService) {
        this.userService = userService;
        this.categoryService = categoryService;
        this.tagService = tagService;
    }

    @Override
    public List<ArticlePreview> getArticleListByPage(Integer page, Integer pageSize) {
        // 1. 查询文章列表
        List<Article> articles = this.baseMapper.getArticleListByPage((page - 1) * pageSize, pageSize);

        // 2. 准备返回的预览列表
        List<ArticlePreview> previews = new ArrayList<>(articles.size());

        // 3. 逐条处理
        for (Article article : articles) {
            ArticlePreview articlePreview = new ArticlePreview();
            // 拷贝共同属性
            BeanUtils.copyProperties(article, articlePreview);

            // 转换 ID 为字符串
            articlePreview.setId(article.getId().toString());

            // 摘要处理：有 summary 用 summary，否则截取 content 前 200 字
            String summary = article.getSummary();
            if (summary != null && !summary.isEmpty()) {
                articlePreview.setSummary(summary);
            } else {
                String content = article.getContent();
                if (content.length() > 200) {
                    articlePreview.setSummary(content.substring(0, 200) + "...");
                } else {
                    articlePreview.setSummary(content);
                }
            }

            // 分类名称
            if (article.getCategoryId() != null) {
                Category category = categoryService.getById(article.getCategoryId());
                articlePreview.setCategoryName(category.getName());
            } else {
                articlePreview.setCategoryName("未分类");
            }

            // 作者头像
            User author = userService.getById(article.getAuthorId());
            articlePreview.setAvatar(author.getAvatar());

            // 分类短链
            articlePreview.setCategoryShortUrl(categoryService.getShortUrlById(article.getCategoryId()));

            // 标签列表
            String[] tagNames = tagService.getTagNamesByArticleId(article.getId());
            articlePreview.setTags(String.join(",", tagNames));

            // 作者昵称
            articlePreview.setAuthorName(author.getNickname());

            // 添加到结果列表
            previews.add(articlePreview);
        }

        return previews;
    }

}
