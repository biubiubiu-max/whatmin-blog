package com.whatmin.front.domain.dto;

import com.whatmin.front.domain.entity.Category;
import lombok.Data;
import java.io.Serializable;

/**
 * 分类信息传输对象（DTO）
 * 用于批量查询、服务间传输等场景
 */
@Data
public class CategoryInfoDTO implements Serializable {
    /**
     * 分类ID
     */
    private Long id;

    /**
     * 分类名称
     */
    private String name;

    /**
     * 短链地址
     */
    private String shortUrl;

    /**
     * 是否为文章分类（0否 1是）
     * 根据实际业务需求决定是否保留此字段
     */
    private Integer isArticle;

    //-------------------------
    // 可选：添加转换方法
    //-------------------------

    /**
     * 从 Category 实体转换为 DTO
     */
    public static CategoryInfoDTO fromEntity(Category entity) {
        if (entity == null) return null;

        CategoryInfoDTO dto = new CategoryInfoDTO();
        dto.setId(entity.getId());
        dto.setName(entity.getName());
        dto.setShortUrl(entity.getShortUrl());
        dto.setIsArticle(entity.getIsArticle());  // 根据需求决定是否保留
        return dto;
    }
}
