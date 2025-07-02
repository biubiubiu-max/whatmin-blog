package com.whatmin.front.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.whatmin.front.domain.dto.ArticleTagBatchDTO;
import com.whatmin.front.domain.entity.Article;
import com.whatmin.front.domain.entity.Category;
import com.whatmin.front.domain.entity.User;
import com.whatmin.front.domain.vo.ArticlePreview;
import com.whatmin.front.domain.vo.ArticleShortLinks;
import com.whatmin.front.domain.vo.ArticleView;
import com.whatmin.front.mapper.ArticleMapper;
import com.whatmin.front.mapper.ArticleTagMapper;
import com.whatmin.front.service.ArticleService;
import com.whatmin.tools.commons.exception.ServerException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Collectors;

/**
 * 文章服务实现类
 * 1. 提供文章列表分页查询
 * 2. 支持文章详情查看
 * 3. 实现关联数据的并发加载优化
 */
@Slf4j
@Service
public class ArticleServiceImpl extends ServiceImpl<ArticleMapper, Article> implements ArticleService {

    private final ThreadPoolTaskExecutor blogExecutor;
    private final UserServiceImpl userService;
    private final CategoryServiceImpl categoryService;
    private final ArticleTagMapper articleTagMapper;

    public ArticleServiceImpl(
            ArticleTagMapper articleTagMapper,
            ThreadPoolTaskExecutor blogExecutor,
            UserServiceImpl userService,
            CategoryServiceImpl categoryService) {
        this.blogExecutor = blogExecutor;
        this.userService = userService;
        this.categoryService = categoryService;
        this.articleTagMapper = articleTagMapper;
    }

    /**
     * 分页获取文章预览列表（含分类/作者/标签信息）
     *
     * @param page     当前页码（从1开始）
     * @param pageSize 每页数量
     * @return 文章预览列表
     */
    @Override
    public List<ArticlePreview> getArticleListByPage(Integer page, Integer pageSize) {
        validatePageParams(page, pageSize);

        int offset = (page - 1) * pageSize;
        List<Article> articles = this.baseMapper.getArticleListByPage(offset, pageSize);

        if (articles.isEmpty()) {
            return Collections.emptyList();
        }

        // 创建并发任务组
        Map<Long, Category> categoryMap = batchLoadCategories(articles);
        Map<Long, User> authorMap = batchLoadAuthors(articles);
        Map<Long, List<String>> tagsMap = getTagNamesByArticleIds(articles.stream()
                .map(Article::getId)
                .collect(Collectors.toSet()));

        return articles.stream()
                .map(article -> convertToPreview(article,
                        categoryMap.get(article.getCategoryId()),
                        authorMap.get(article.getAuthorId()),
                        tagsMap.get(article.getId())))
                .collect(Collectors.toList());
    }

    /**
     * 获取所有文章的短链信息
     *
     * @return 短链列表
     */
    @Override
    public List<ArticleShortLinks> getArticleListByShortLinks() {
        return this.baseMapper.getAllArticleShortLinks();
    }

    /**
     * 用户查看完整文章详情
     *
     * @param shortUrl 文章短链
     * @return 文章视图对象
     * @throws ServerException 文章不存在时抛出
     */
    @Override
    public ArticleView userViewArticle(String shortUrl) {
        Article article = getArticleByShortUrl(shortUrl);
        ArticleView articleView = new ArticleView();
        BeanUtils.copyProperties(article, articleView);
        articleView.setId(article.getId().toString());

        // 并行加载关联数据
        CompletableFuture<Map<Long, List<String>>> tagsFuture = loadTagsAsync(article);
        CompletableFuture<Map<Long, User>> authorFuture = loadAuthorAsync(article);

        // 等待所有异步任务完成
        CompletableFuture.allOf(tagsFuture, authorFuture).join();

        // 处理标签
        Map<Long, List<String>> tagsMap = tagsFuture.join();
        articleView.setTags(getFormattedTags(tagsMap.get(article.getId())));

        // 处理作者
        Map<Long, User> authorMap = authorFuture.join();
        User author = authorMap.get(article.getAuthorId());
        articleView.setAuthorName(author != null ? author.getNickname() : "");

        // 处理评论ID
        articleView.setCommentId(article.getCommentId() != null ?
                article.getCommentId().toString() : null);

        return articleView;
    }

    /**
     * 批量加载分类信息
     *
     * @param articles 文章列表
     * @return 分类映射表
     */
    private Map<Long, Category> batchLoadCategories(List<Article> articles) {
        Set<Long> categoryIds = extractValidIds(articles, Article::getCategoryId);
        if (categoryIds.isEmpty()) {
            return Collections.emptyMap();
        }
        return categoryService.listByIds(categoryIds)
                .stream()
                .collect(Collectors.toMap(Category::getId, category -> category));
    }

    /**
     * 批量加载作者信息
     *
     * @param articles 文章列表
     * @return 作者映射表
     */
    private Map<Long, User> batchLoadAuthors(List<Article> articles) {
        Set<Long> authorIds = extractValidIds(articles, Article::getAuthorId);
        if (authorIds.isEmpty()) {
            return Collections.emptyMap();
        }
        return userService.listByIds(authorIds)
                .stream()
                .collect(Collectors.toMap(User::getId, user -> user));
    }

    /**
     * 提取实体中的有效ID集合
     *
     * @param entities    实体列表
     * @param idExtractor ID提取函数
     * @return 有效ID集合
     */
    private <T, R> Set<R> extractValidIds(List<T> entities, java.util.function.Function<T, R> idExtractor) {
        return entities.stream()
                .map(idExtractor)
                .filter(Objects::nonNull)
                .collect(Collectors.toSet());
    }

    /**
     * 异步加载标签数据
     *
     * @param article 文章实体
     * @return 标签映射Future
     */
    private CompletableFuture<Map<Long, List<String>>> loadTagsAsync(Article article) {
        return CompletableFuture.supplyAsync(() ->
                        getTagNamesByArticleIds(Collections.singleton(article.getId())),
                blogExecutor
        );
    }

    /**
     * 异步加载作者数据
     *
     * @param article 文章实体
     * @return 作者映射Future
     */
    private CompletableFuture<Map<Long, User>> loadAuthorAsync(Article article) {
        return CompletableFuture.supplyAsync(() ->
                        batchLoadAuthors(Collections.singletonList(article)),
                blogExecutor
        );
    }

    /**
     * 格式化标签列表为逗号分隔字符串
     *
     * @param tags 标签列表
     * @return 格式化后的字符串
     */
    private String getFormattedTags(List<String> tags) {
        return tags != null && !tags.isEmpty() ? String.join(",", tags) : "";
    }

    /**
     * 转换文章为预览对象
     *
     * @param article  文章实体
     * @param category 分类信息
     * @param author   作者信息
     * @param tags     标签列表
     * @return 预览对象
     */
    private ArticlePreview convertToPreview(Article article,
                                            Category category,
                                            User author,
                                            List<String> tags) {
        ArticlePreview preview = new ArticlePreview();
        BeanUtils.copyProperties(article, preview);
        preview.setId(article.getId().toString());

        fillSummary(preview, article);
        fillCategoryInfo(preview, category);

        fillAuthorInfo(preview, author);
        fillTags(preview, tags);

        return preview;
    }

    /**
     * 填充摘要信息
     * 优先使用自定义摘要，否则截取内容前200字
     */
    private void fillSummary(ArticlePreview preview, Article article) {
        String summary = article.getSummary();
        preview.setSummary(summary != null && !summary.isEmpty() ?
                summary :
                (article.getContent().length() > 200 ?
                        article.getContent().substring(0, 200) + "..." :
                        article.getContent()));
    }

    /**
     * 填充分类信息
     * 使用分类名称和短链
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
     * 包含昵称和头像
     */
    private void fillAuthorInfo(ArticlePreview preview, User author) {
        if (author != null) {
            preview.setAuthorName(author.getNickname());
            preview.setAvatar(author.getAvatar());
        }
    }

    /**
     * 填充标签信息
     * 逗号分隔的标签字符串
     */
    private void fillTags(ArticlePreview preview, List<String> tags) {
        preview.setTags(getFormattedTags(tags));
    }

    /**
     * 获取文章关联的标签名称
     *
     * @param articleIds 文章ID集合
     * @return 标签映射表（文章ID -> 标签列表）
     */
    public Map<Long, List<String>> getTagNamesByArticleIds(Collection<Long> articleIds) {
        if (articleIds == null || articleIds.isEmpty()) {
            return Collections.emptyMap();
        }

        List<ArticleTagBatchDTO> tagList = articleTagMapper.batchSelectByArticleIds(new ArrayList<>(articleIds));
        return tagList.stream()
                .collect(Collectors.groupingBy(
                        ArticleTagBatchDTO::getArticleId,
                        Collectors.mapping(ArticleTagBatchDTO::getName, Collectors.toList())
                ));
    }

    /**
     * 通过短链获取文章实体
     *
     * @param shortUrl 文章短链
     * @return 文章实体
     * @throws ServerException 文章不存在时抛出
     */
    private Article getArticleByShortUrl(String shortUrl) {
        Article article = this.baseMapper.getArticleByShortUrl(shortUrl);
        if (article == null) {
            throw new ServerException("文章被外星人偷走了～!");
        }
        return article;
    }

    /**
     * 校验分页参数
     *
     * @param page     当前页码
     * @param pageSize 每页数量
     * @throws IllegalArgumentException 参数非法时抛出
     */
    private void validatePageParams(Integer page, Integer pageSize) {
        if (page == null || page < 1) {
            throw new IllegalArgumentException("页码必须大于等于1");
        }
        if (pageSize == null || pageSize < 1 || pageSize > 100) {
            throw new IllegalArgumentException("每页数量必须在1-100之间");
        }
    }
}