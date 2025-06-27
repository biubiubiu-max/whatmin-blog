package com.whatmin.front.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.whatmin.front.domain.dto.ArticleTagBatchDTO;
import com.whatmin.front.domain.entity.ArticleTag;

import com.whatmin.front.mapper.ArticleTagMapper;
import com.whatmin.front.service.ArticleTagService;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

/**
 * @author sunjianfeng
 * @description 针对表【n_article_tag】的数据库操作Service实现
 * @createDate 2025-05-19 17:02:15
 */
@Service
public class ArticleTagServiceImpl extends ServiceImpl<ArticleTagMapper, ArticleTag>
        implements ArticleTagService {

    private final ArticleTagMapper articleTagMapper;

    public ArticleTagServiceImpl(ArticleTagMapper articleTagMapper) {
        this.articleTagMapper = articleTagMapper;
    }

    public Map<Long, List<String>> getTagNamesByArticleIds(Collection<Long> articleIds) {
        if (articleIds == null || articleIds.isEmpty()) {
            return Collections.emptyMap();
        }

        List<ArticleTagBatchDTO> tagList = articleTagMapper.batchSelectByArticleIds(new ArrayList<>(articleIds));

        return tagList
                .stream()
                .collect(Collectors.groupingBy(
                        ArticleTagBatchDTO::getArticleId,
                        Collectors.mapping(
                                ArticleTagBatchDTO::getName,
                                Collectors.toList()
                        )
                ));
    }

}




