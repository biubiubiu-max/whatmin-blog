package com.whatmin.front.controller;


import com.whatmin.front.service.NWebsiteInfoService;
import com.whatmin.tools.commons.common.R;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/websiteInfo")
public class WebsiteInfo {
    private final NWebsiteInfoService websiteInfoService;

    public WebsiteInfo(NWebsiteInfoService websiteInfoService) {
        this.websiteInfoService = websiteInfoService;
    }

    @GetMapping
    public R<Map<String, String>> getWebsiteInfo() {
        return R.ok(websiteInfoService.getAllWebsiteInfo());
    }
}
