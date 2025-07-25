package com.whatmin.front.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.whatmin.front.domain.entity.NWebsiteInfo;

import java.util.List;

/**
* @author sunjianfeng
* @description 针对表【n_website_info】的数据库操作Mapper
* @createDate 2025-07-25 14:31:29
* @Entity generator.domain.NWebsiteInfo
*/
public interface NWebsiteInfoMapper extends BaseMapper<NWebsiteInfo> {
    List<NWebsiteInfo> selectAllWebsiteInfo();

    NWebsiteInfo selectOneByKey(String key);

    int updateById(NWebsiteInfo websiteInfo);
}




