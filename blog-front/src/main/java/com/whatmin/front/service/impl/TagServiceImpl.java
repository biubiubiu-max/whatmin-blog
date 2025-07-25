package com.whatmin.front.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.whatmin.front.domain.entity.Tag;
import com.whatmin.front.mapper.ArticleTagMapper;
import com.whatmin.front.mapper.TagMapper;
import com.whatmin.front.service.TagService;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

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
    public List<String> getTagNamesByArticleId(Long articleId) {
        return articleTagMapper.getTagNamesByArticleId(articleId);
    }

    @Override
    public List<Tag> getAllTagNames() {
        // 查询所有未被逻辑删除的标签，并按 id 升序排序
        return list().stream()
                .filter(tag -> !tag.isDeleted())
                .sorted((t1, t2) -> t1.getId().compareTo(t2.getId()))  // 按 id 升序排序
                .peek(tag -> tag.setDeletedAt(null))  // 移除逻辑删除字段信息
                .collect(Collectors.toList());
    }

}




