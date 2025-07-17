package com.whatmin.front.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.whatmin.front.domain.entity.Article;
import com.whatmin.front.domain.vo.ArticlePreview;
import com.whatmin.front.mapper.ArticleMapper;
import com.whatmin.front.service.ArticleService;
import com.whatmin.tools.commons.exception.ServerException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.*;

/**
 * 文章服务实现类
 * 1. 提供文章列表分页查询
 * 2. 支持文章详情查看
 * 3. 实现关联数据的并发加载优化
 */
@Slf4j
@Service
public class ArticleServiceImpl extends ServiceImpl<ArticleMapper, Article> implements ArticleService {
    /**
     * 直接查询流量最多的10条
     *
     * @return 文章预览列表
     */
    @Override
    public List<ArticlePreview> getArticleListTopViews() {
        return this.baseMapper.getArticleTopViewsTen();
    }

    /**
     * 用户查看完整文章详情
     *
     * @param shortUrl 文章短链
     * @return 文章视图对象
     * @throws ServerException 文章不存在时抛出
     */
    @Override
    public ArticlePreview userViewArticle(String shortUrl) {
        return getArticleByShortUrl(shortUrl);
    }

    /**
     * 通过短链获取文章实体
     *
     * @param shortUrl 文章短链
     * @return 文章实体
     * @throws ServerException 文章不存在时抛出
     */
    private ArticlePreview getArticleByShortUrl(String shortUrl) {
        if (shortUrl == null || shortUrl.isEmpty()) {
            throw new ServerException("短链不能为空");
        }
        ArticlePreview article = this.baseMapper.getArticleByShortUrl(shortUrl);
        if (article == null) {
            throw new ServerException("文章被外星人偷走了～!");
        }
        return article;
    }
}