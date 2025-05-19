package com.whatmin.front.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.whatmin.front.domain.entity.ArticleTag;
import org.apache.ibatis.annotations.Select;

/**
 * @author sunjianfeng
 * @description 针对表【n_article_tag】的数据库操作Mapper
 * @createDate 2025-05-19 17:02:15
 * @Entity generator.domain.NArticleTag
 */
public interface ArticleTagMapper extends BaseMapper<ArticleTag> {
    @Select("SELECT COUNT(*) FROM article_tag WHERE tag_id = #{tagId}")
    int countArticlesByTagId(Long tagId);

    @Select("SELECT t.name FROM tag t JOIN article_tag at ON t.id = at.tag_id WHERE at.article_id = #{articleId}")
    String[] getTagNamesByArticleId(Long articleId);
}




