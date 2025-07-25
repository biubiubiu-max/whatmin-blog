package com.whatmin.front.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.whatmin.front.domain.entity.Tag;

import java.util.List;

/**
* @author sunjianfeng
* @description 针对表【n_tag】的数据库操作Service
* @createDate 2025-05-19 16:57:12
*/
public interface TagService extends IService<Tag> {

    List<String> getTagNamesByArticleId(Long articleId);

    List<Tag> getAllTagNames();
}
