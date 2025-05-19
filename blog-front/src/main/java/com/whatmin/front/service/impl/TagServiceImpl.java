package com.whatmin.front.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.whatmin.front.domain.entity.Tag;
import com.whatmin.front.mapper.ArticleTagMapper;
import com.whatmin.front.mapper.TagMapper;
import com.whatmin.front.service.TagService;
import org.springframework.stereotype.Service;

/**
 * @author sunjianfeng
 * @description 针对表【n_tag】的数据库操作Service实现
 * @createDate 2025-05-19 16:57:12
 */
@Service
public class TagServiceImpl extends ServiceImpl<TagMapper, Tag>
        implements TagService {
    private final ArticleTagMapper articleTagMapper;

    public TagServiceImpl(ArticleTagMapper articleTagMapper) {
        this.articleTagMapper = articleTagMapper;
    }

    @Override
    public String[] getTagNamesByArticleId(Long articleId) {
        return articleTagMapper.getTagNamesByArticleId(articleId);
    }
}




