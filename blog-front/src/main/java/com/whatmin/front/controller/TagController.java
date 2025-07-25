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

@Slf4j
@Validated
@RestController
@RequestMapping("/public/tag")
public class TagController {
    private final TagService tagService;

    public TagController(TagService tagService) {
        this.tagService = tagService;
    }

    @GetMapping("/names")
    public R<List<Tag>> listTagNamesApi() {
        return R.ok(tagService.getAllTagNames());
    }
}
