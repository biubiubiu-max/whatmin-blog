package com.whatmin.front.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.whatmin.front.domain.entity.Article;
import com.whatmin.front.domain.vo.ArticlePreview;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface ArticleMapper extends BaseMapper<Article> {
    /**
     * 分页查询文章
     */
    List<Article> getArticleListByPage(Integer page, Integer pageSize);

    /**
     * 查询出like次数最的多10条文章
     * 这里没有与getArticleTopViewsTen和在一起是因为其实我也没有想好
     * 担心哪天我又想搞什么新的查询方式，所以就单独开一个方法 包括sql也是单独写的
     * @return ArticleTopViews
     */
    List<ArticlePreview> getArticleTopLikeTen();

    /**
     * 查询出views次数最多的10条文章
     * @return ArticleTopViews
     */
    List<ArticlePreview> getArticleTopViewsTen();

    ArticlePreview getArticleByShortUrl(String shortUrl);
}
