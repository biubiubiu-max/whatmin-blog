package com.whatmin.front.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.whatmin.front.domain.dto.ArticleTagBatchDTO;
import com.whatmin.front.domain.entity.Article;
import com.whatmin.front.domain.entity.Category;
import com.whatmin.front.domain.entity.User;
import com.whatmin.front.domain.vo.ArticlePreview;
import com.whatmin.front.domain.vo.ArticleShortLinks;
import com.whatmin.front.mapper.ArticleMapper;
import com.whatmin.front.mapper.ArticleTagMapper;
import com.whatmin.front.service.ArticleService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Collectors;


@Slf4j
@Service
public class ArticleServiceImpl extends ServiceImpl<ArticleMapper, Article> implements ArticleService {

    private final ThreadPoolTaskExecutor blogExecutor;
    private final UserServiceImpl userService;
    private final CategoryServiceImpl categoryService;

    private final ArticleTagMapper articleTagMapper;


    public ArticleServiceImpl(ArticleMapper articleMapper, ArticleTagMapper articleTagMapper, ThreadPoolTaskExecutor blogExecutor, UserServiceImpl userService, CategoryServiceImpl categoryService) {
        this.blogExecutor = blogExecutor;
        this.userService = userService;
        this.categoryService = categoryService;
        this.articleTagMapper = articleTagMapper;
    }

    @Override
    public List<ArticlePreview> getArticleListByPage(Integer page, Integer pageSize) {
        // 计算分页参数
        int offset = (page - 1) * pageSize;
        List<Article> articles = this.baseMapper.getArticleListByPage(offset, pageSize);

        if (articles.isEmpty()) {
            return Collections.emptyList();
        }

        // 批量预加载所有关联数据
        Map<Long, Article> articleMap = articles.stream().collect(Collectors.toMap(Article::getId, article -> article));
        Set<Long> articleIds = articleMap.keySet();

        // 并行批量加载关联数据
        CompletableFuture<Map<Long, Category>> categoryFuture = CompletableFuture.supplyAsync(() -> batchLoadCategories(articles), blogExecutor);
        CompletableFuture<Map<Long, User>> authorFuture = CompletableFuture.supplyAsync(() -> batchLoadAuthors(articles), blogExecutor);
        CompletableFuture<Map<Long, List<String>>> tagsFuture = CompletableFuture.supplyAsync(() -> getTagNamesByArticleIds(articleIds), blogExecutor);

        // 等待所有批量查询完成
        CompletableFuture.allOf(categoryFuture, authorFuture, tagsFuture).join();

        // 获取批量查询结果
        Map<Long, Category> categoryMap = categoryFuture.join();
        Map<Long, User> authorMap = authorFuture.join();
        Map<Long, List<String>> tagsMap = tagsFuture.join();

        // 转换预览对象
        List<ArticlePreview> previews = new ArrayList<>(articles.size());
        for (Article article : articles) {
            ArticlePreview preview = convertToPreview(article, categoryMap.get(article.getCategoryId()), authorMap.get(article.getAuthorId()), tagsMap.get(article.getId()));
            previews.add(preview);
        }

        return previews;
    }

    /**
     * 查询文章断链
     *
     * @return List<ArticleShortLinks>
     */
    @Override
    public List<ArticleShortLinks> getArticleListByShortLinks() {
        return this.baseMapper.getAllArticleShortLinks();
    }

    /**
     * 批量加载分类信息
     */
    private Map<Long, Category> batchLoadCategories(List<Article> articles) {
        Set<Long> categoryIds = articles.stream().map(Article::getCategoryId).filter(id -> id != null && id > 0).collect(Collectors.toSet());

        if (categoryIds.isEmpty()) {
            return Collections.emptyMap();
        }

        return categoryService.listByIds(categoryIds).stream().collect(Collectors.toMap(Category::getId, category -> category));
    }

    /**
     * 批量加载作者信息
     */
    private Map<Long, User> batchLoadAuthors(List<Article> articles) {
        Set<Long> authorIds = articles.stream().map(Article::getAuthorId).filter(id -> id != null && id > 0).collect(Collectors.toSet());

        if (authorIds.isEmpty()) {
            return Collections.emptyMap();
        }

        return userService.listByIds(authorIds).stream().collect(Collectors.toMap(User::getId, user -> user));
    }

    /**
     * 转换文章为预览对象（同步版）
     */
    private ArticlePreview convertToPreview(Article article, Category category, User author, List<String> tags) {
        ArticlePreview preview = new ArticlePreview();
        BeanUtils.copyProperties(article, preview);

        preview.setId(article.getId().toString());

        // 填充摘要
        fillSummary(preview, article);

        // 填充分类信息
        fillCategoryInfo(preview, category);

        // 填充作者信息
        fillAuthorInfo(preview, author);

        // 填充标签信息
        fillTags(preview, tags);

        return preview;
    }

    /**
     * 填充摘要信息
     */
    private void fillSummary(ArticlePreview preview, Article article) {
        String summary = article.getSummary();
        if (summary == null || summary.isEmpty()) {
            String content = article.getContent();
            preview.setSummary(content.length() > 200 ? content.substring(0, 200) + "..." : content);
        } else {
            preview.setSummary(summary);
        }
    }

    /**
     * 填充分类信息
     */
    private void fillCategoryInfo(ArticlePreview preview, Category category) {
        if (category != null) {
            preview.setCategoryName(category.getName());
            preview.setCategoryShortUrl(categoryService.getShortUrlById(category.getId()));
        } else {
            preview.setCategoryName("未分类");
            preview.setCategoryShortUrl("");
        }
    }

    /**
     * 填充作者信息
     */
    private void fillAuthorInfo(ArticlePreview preview, User author) {
        if (author != null) {
            preview.setAuthorName(author.getNickname());
            preview.setAvatar(author.getAvatar());
        }
    }

    /**
     * 填充标签信息（优化拼接）
     */
    private void fillTags(ArticlePreview preview, List<String> tags) {
        if (tags != null && !tags.isEmpty()) {
            preview.setTags(String.join(",", tags));
        } else {
            preview.setTags("");
        }
    }

    public Map<Long, List<String>> getTagNamesByArticleIds(Collection<Long> articleIds) {
        if (articleIds == null || articleIds.isEmpty()) {
            return Collections.emptyMap();
        }

        List<ArticleTagBatchDTO> tagList = articleTagMapper.batchSelectByArticleIds(new ArrayList<>(articleIds));

        return tagList.stream().collect(Collectors.groupingBy(ArticleTagBatchDTO::getArticleId, Collectors.mapping(ArticleTagBatchDTO::getName, Collectors.toList())));
    }
}