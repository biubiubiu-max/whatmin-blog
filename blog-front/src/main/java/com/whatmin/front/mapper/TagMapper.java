package com.whatmin.front.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.whatmin.front.domain.entity.Tag;
import org.apache.ibatis.annotations.Mapper;

import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
* @author sunjianfeng
* @description 针对表【n_tag】的数据库操作Mapper
* @createDate 2025-05-19 16:57:12
* @Entity generator.domain.NTag
*/
@Mapper
public interface TagMapper extends BaseMapper<Tag> {
}




