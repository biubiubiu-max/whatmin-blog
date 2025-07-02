package com.whatmin.front.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.whatmin.front.domain.dto.ArticleTagBatchDTO;
import com.whatmin.front.domain.entity.ArticleTag;
import com.whatmin.front.domain.vo.ArticleShortLinks;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * @author sunjianfeng
 * @description 针对表【n_article_tag】的数据库操作Mapper
 * @createDate 2025-05-19 17:02:15
 * @Entity generator.domain.NArticleTag
 */
public interface ArticleTagMapper extends BaseMapper<ArticleTag> {
    int countArticlesByTagId(Long tagId);

    List<String> getTagNamesByArticleId(Long articleId);

    List<ArticleTagBatchDTO> batchSelectByArticleIds(@Param("articleIds") List<Long> articleIds);
}