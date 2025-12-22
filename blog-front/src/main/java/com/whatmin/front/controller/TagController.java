package com.whatmin.front.controller;

import com.whatmin.front.domain.entity.Tag;
import com.whatmin.front.service.TagService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.whatmin.tools.commons.common.R;

import java.util.List;

/**
 * 标签公开接口
 *
 * 提供标签名称列表的查询接口。
 * 基础路径：/public/tag
 */
@Slf4j
@Validated
@RestController
@RequestMapping("/public/tag")
public class TagController {
    private final TagService tagService;

    public TagController(TagService tagService) {
        this.tagService = tagService;
    }

    /**
     * 获取全部标签名称列表
     *
     * @return 统一响应体，包含标签列表
     */
    @GetMapping("/names")
    public R<List<Tag>> listTagNamesApi() {
        return R.ok(tagService.getAllTagNames());
    }
}
