package com.whatmin.front.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.whatmin.front.domain.entity.NWebsiteInfo;

import java.util.Map;

/**
* @author sunjianfeng
* @description 针对表【n_website_info】的数据库操作Service
* @createDate 2025-07-25 14:31:29
*/
public interface NWebsiteInfoService extends IService<NWebsiteInfo> {
    String getWebsiteInfo(String key);

    Map<String, String> getAllWebsiteInfo();

    boolean updateWebsiteInfo(String key, String value);
}
