package com.whatmin.front.domain.vo;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Data
public class ArticleShortLinks {
    /**
     * 文章ID
     */
    private Long id;

    /**
     * 文章标题
     */
    private String title;

    /**
     * 短链
     */
    private String shortUrl;

    /**
     * 创建时间
     */
    private transient LocalDateTime createdAt;

    @JsonProperty("createdAt")
    public String getUpdatedAt() {
        if (createdAt == null) return "";
        // 格式化时间：2024-10-27 19:43:00
        return createdAt.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
    }
}
