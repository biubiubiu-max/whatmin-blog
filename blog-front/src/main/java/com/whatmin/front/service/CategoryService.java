package com.whatmin.front.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.whatmin.front.domain.entity.Category;

/**
* @author sunjianfeng
* @description 针对表【n_category】的数据库操作Service
* @createDate 2025-05-19 16:51:48
*/
public interface CategoryService extends IService<Category> {

    String getShortUrlById(Long id);
}
