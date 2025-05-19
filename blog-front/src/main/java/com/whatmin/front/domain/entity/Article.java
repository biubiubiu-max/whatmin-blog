package com.whatmin.front.domain.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;


@Data
@TableName("n_article")
public class Article implements Serializable {
    /**
     *
     */
    @TableId
    private Long id;

    /**
     *
     */
    private String title;

    /**
     *
     */
    private String summary;

    /**
     *
     */
    private String aiSummary;

    /**
     *
     */
    private String leadIn;

    /**
     *
     */
    private Object toc;

    /**
     *
     */
    private String content;

    /**
     *
     */
    private Long authorId;

    /**
     *
     */
    private String cover;

    /**
     *
     */
    private Long categoryId;

    /**
     *
     */
    private Integer views;

    /**
     *
     */
    private Integer likes;

    /**
     *
     */
    private Integer comments;

    /**
     *
     */
    private Long commentId;

    /**
     *
     */
    private String shortUrl;

    /**
     *
     */
    private Integer isPublished;

    /**
     *
     */
    private Date createdAt;

    /**
     *
     */
    private Date updatedAt;

    /**
     *
     */
    private Date deletedAt;

    /**
     *
     */
    private Integer isTop;

    /**
     *
     */
    private Integer isHot;

    /**
     *
     */
    private Integer isOriginal;

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;

    @Override
    public boolean equals(Object that) {
        if (this == that) {
            return true;
        }
        if (that == null) {
            return false;
        }
        if (getClass() != that.getClass()) {
            return false;
        }
        Article other = (Article) that;
        return (this.getId() == null ? other.getId() == null : this.getId().equals(other.getId()))
                && (this.getTitle() == null ? other.getTitle() == null : this.getTitle().equals(other.getTitle()))
                && (this.getSummary() == null ? other.getSummary() == null : this.getSummary().equals(other.getSummary()))
                && (this.getAiSummary() == null ? other.getAiSummary() == null : this.getAiSummary().equals(other.getAiSummary()))
                && (this.getLeadIn() == null ? other.getLeadIn() == null : this.getLeadIn().equals(other.getLeadIn()))
                && (this.getToc() == null ? other.getToc() == null : this.getToc().equals(other.getToc()))
                && (this.getContent() == null ? other.getContent() == null : this.getContent().equals(other.getContent()))
                && (this.getAuthorId() == null ? other.getAuthorId() == null : this.getAuthorId().equals(other.getAuthorId()))
                && (this.getCover() == null ? other.getCover() == null : this.getCover().equals(other.getCover()))
                && (this.getCategoryId() == null ? other.getCategoryId() == null : this.getCategoryId().equals(other.getCategoryId()))
                && (this.getViews() == null ? other.getViews() == null : this.getViews().equals(other.getViews()))
                && (this.getLikes() == null ? other.getLikes() == null : this.getLikes().equals(other.getLikes()))
                && (this.getComments() == null ? other.getComments() == null : this.getComments().equals(other.getComments()))
                && (this.getCommentId() == null ? other.getCommentId() == null : this.getCommentId().equals(other.getCommentId()))
                && (this.getShortUrl() == null ? other.getShortUrl() == null : this.getShortUrl().equals(other.getShortUrl()))
                && (this.getIsPublished() == null ? other.getIsPublished() == null : this.getIsPublished().equals(other.getIsPublished()))
                && (this.getCreatedAt() == null ? other.getCreatedAt() == null : this.getCreatedAt().equals(other.getCreatedAt()))
                && (this.getUpdatedAt() == null ? other.getUpdatedAt() == null : this.getUpdatedAt().equals(other.getUpdatedAt()))
                && (this.getDeletedAt() == null ? other.getDeletedAt() == null : this.getDeletedAt().equals(other.getDeletedAt()))
                && (this.getIsTop() == null ? other.getIsTop() == null : this.getIsTop().equals(other.getIsTop()))
                && (this.getIsHot() == null ? other.getIsHot() == null : this.getIsHot().equals(other.getIsHot()))
                && (this.getIsOriginal() == null ? other.getIsOriginal() == null : this.getIsOriginal().equals(other.getIsOriginal()));
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((getId() == null) ? 0 : getId().hashCode());
        result = prime * result + ((getTitle() == null) ? 0 : getTitle().hashCode());
        result = prime * result + ((getSummary() == null) ? 0 : getSummary().hashCode());
        result = prime * result + ((getAiSummary() == null) ? 0 : getAiSummary().hashCode());
        result = prime * result + ((getLeadIn() == null) ? 0 : getLeadIn().hashCode());
        result = prime * result + ((getToc() == null) ? 0 : getToc().hashCode());
        result = prime * result + ((getContent() == null) ? 0 : getContent().hashCode());
        result = prime * result + ((getAuthorId() == null) ? 0 : getAuthorId().hashCode());
        result = prime * result + ((getCover() == null) ? 0 : getCover().hashCode());
        result = prime * result + ((getCategoryId() == null) ? 0 : getCategoryId().hashCode());
        result = prime * result + ((getViews() == null) ? 0 : getViews().hashCode());
        result = prime * result + ((getLikes() == null) ? 0 : getLikes().hashCode());
        result = prime * result + ((getComments() == null) ? 0 : getComments().hashCode());
        result = prime * result + ((getCommentId() == null) ? 0 : getCommentId().hashCode());
        result = prime * result + ((getShortUrl() == null) ? 0 : getShortUrl().hashCode());
        result = prime * result + ((getIsPublished() == null) ? 0 : getIsPublished().hashCode());
        result = prime * result + ((getCreatedAt() == null) ? 0 : getCreatedAt().hashCode());
        result = prime * result + ((getUpdatedAt() == null) ? 0 : getUpdatedAt().hashCode());
        result = prime * result + ((getDeletedAt() == null) ? 0 : getDeletedAt().hashCode());
        result = prime * result + ((getIsTop() == null) ? 0 : getIsTop().hashCode());
        result = prime * result + ((getIsHot() == null) ? 0 : getIsHot().hashCode());
        result = prime * result + ((getIsOriginal() == null) ? 0 : getIsOriginal().hashCode());
        return result;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", id=").append(id);
        sb.append(", title=").append(title);
        sb.append(", summary=").append(summary);
        sb.append(", aiSummary=").append(aiSummary);
        sb.append(", leadIn=").append(leadIn);
        sb.append(", toc=").append(toc);
        sb.append(", content=").append(content);
        sb.append(", authorId=").append(authorId);
        sb.append(", cover=").append(cover);
        sb.append(", categoryId=").append(categoryId);
        sb.append(", views=").append(views);
        sb.append(", likes=").append(likes);
        sb.append(", comments=").append(comments);
        sb.append(", commentId=").append(commentId);
        sb.append(", shortUrl=").append(shortUrl);
        sb.append(", isPublished=").append(isPublished);
        sb.append(", createdAt=").append(createdAt);
        sb.append(", updatedAt=").append(updatedAt);
        sb.append(", deletedAt=").append(deletedAt);
        sb.append(", isTop=").append(isTop);
        sb.append(", isHot=").append(isHot);
        sb.append(", isOriginal=").append(isOriginal);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append("]");
        return sb.toString();
    }
}
