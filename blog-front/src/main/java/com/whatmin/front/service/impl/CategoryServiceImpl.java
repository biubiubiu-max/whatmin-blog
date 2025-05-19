package com.whatmin.front.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.whatmin.front.domain.entity.Category;
import com.whatmin.front.mapper.CategoryMapper;
import com.whatmin.front.service.CategoryService;
import org.springframework.stereotype.Service;

/**
* @author sunjianfeng
* @description 针对表【n_category】的数据库操作Service实现
* @createDate 2025-05-19 16:51:48
*/
@Service
public class CategoryServiceImpl extends ServiceImpl<CategoryMapper, Category>
    implements CategoryService {

    @Override
    public String getShortUrlById(Long id) {
        Category category = getById(id);
        return category != null ? category.getShortUrl() : null;
    }
}




