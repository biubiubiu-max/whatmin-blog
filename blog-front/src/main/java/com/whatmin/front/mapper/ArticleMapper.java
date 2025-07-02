package com.whatmin.front.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.whatmin.front.domain.entity.Article;
import com.whatmin.front.domain.vo.ArticleShortLinks;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface ArticleMapper extends BaseMapper<Article> {
    /**
     * 分页查询文章
     */
    List<Article> getArticleListByPage(Integer page, Integer pageSize);

    List<ArticleShortLinks> getAllArticleShortLinks();

    Article getArticleByShortUrl(String shortUrl);
}
