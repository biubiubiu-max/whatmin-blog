package com.whatmin.front.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.whatmin.front.domain.entity.NWebsiteInfo;
import com.whatmin.front.mapper.NWebsiteInfoMapper;
import com.whatmin.front.service.NWebsiteInfoService;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @author sunjianfeng
 * @description 针对表【n_website_info】的数据库操作Service实现
 * @createDate 2025-07-25 14:31:29
 */
@Service
public class NWebsiteInfoServiceImpl extends ServiceImpl<NWebsiteInfoMapper, NWebsiteInfo>
        implements NWebsiteInfoService {

    @Override
    public String getWebsiteInfo(String key) {
        NWebsiteInfo websiteInfo = this.baseMapper.selectOneByKey(key);
        return websiteInfo == null ? null : websiteInfo.getValue();
    }

    @Override
    public Map<String, String> getAllWebsiteInfo() {
        List<NWebsiteInfo> websiteInfoList = this.baseMapper.selectAllWebsiteInfo();
        Map<String, String> websiteInfoMap = new HashMap<>();
        for (NWebsiteInfo info : websiteInfoList) {
            websiteInfoMap.put(info.getKey(), info.getValue());
        }
        return websiteInfoMap;
    }

    @Override
    public boolean updateWebsiteInfo(String key, String value) {
        NWebsiteInfo websiteInfo = this.baseMapper.selectOneByKey(key);
        if (websiteInfo != null) {
            websiteInfo.setValue(value);
            return this.baseMapper.updateById(websiteInfo) > 0;
        }
        return false;
    }
}




