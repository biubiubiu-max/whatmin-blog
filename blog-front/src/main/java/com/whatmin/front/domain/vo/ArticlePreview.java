package com.whatmin.front.domain.vo;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import org.junit.platform.engine.TestDescriptor;

import java.lang.reflect.Array;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

/**
 * @author jf.sun
 */
@Slf4j
@Data
public class ArticlePreview {
    private String id;

    /**
     * 文章标题
     */
    private String title;

    /**
     * 文章短链接
     */
    private String shortUrl;

    /**
     * 作者名字
     */
    private String authorNickname;

    /**
     * 文章简介
     */
    private String summary;

    /**
     * 作者头像
     */
    private String avatar;

    /**
     * 文章封面
     */
    private String cover;

    /**
     * 文章浏览量
     */
    private Integer views;

    /**
     * 文章点赞量
     */
    private Integer likes;

    /**
     * 文章分类名称
     */
    private String categoryName;

    /**
     * 文章分类短链接
     */
    private String categoryShortUrl;

    /**
     * 文章标签
     */
    private List<String> tags;

    @JsonProperty("tags")
    private void getTags(String tagsStr) {
        log.info("tagsStr: {}", tagsStr);
        if (tagsStr == null || tagsStr.isEmpty()) {
            this.tags = new ArrayList<>();
            return;
        }
        // 去除两边的 [ 和 ]，然后按 "," 分割成数组
        String[] tagsArray = tagsStr
                .replaceAll("^\\[|\\]$", "")  // 去掉 []
                .split(",");
        this.tags = Arrays.stream(tagsArray)
                .map(String::trim)
                .filter(tag -> !tag.isEmpty())
                .collect(Collectors.toList());
    }


    /**
     * 文章评论量
     */
    private Integer comments;

    private Long commentId;

    /**
     * 是否置顶
     */
    private Boolean isTop;
    private Boolean isHot;

    /**
     * 文章创建时间（发布时间，以这个为准）
     */
    private LocalDateTime createdAt;

    /**
     * 文章更新时间
     */
    private LocalDateTime updatedAt;

    @JsonProperty("createdAt")
    public String getCreatedAt() {
        // 格式化时间：2024-10-27 19:43:00
        if (createdAt == null) return "";
        return createdAt.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
    }

    @JsonProperty("updatedAt")
    public String getUpdatedAt() {
        if (updatedAt == null) return "";
        // 格式化时间：2024-10-27 19:43:00
        return updatedAt.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
    }
}
