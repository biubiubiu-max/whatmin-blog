package com.whatmin.front.domain.dto;

import com.whatmin.front.domain.entity.User;
import lombok.Data;
import java.io.Serializable;

/**
 * 用户信息传输对象（DTO）
 * 用于批量查询、服务间传输等场景
 */
@Data
public class UserInfoDTO implements Serializable {
    private static final long serialVersionUID = 1L;

    /**
     * 用户ID（与实体一致）
     */
    private Long id;

    /**
     * 用户昵称（前端展示用）
     */
    private String nickname;

    /**
     * 用户头像（前端展示用）
     */
    private String avatar;

    //-------------------------
    // 可选：按需扩展字段
    //-------------------------

    /**
     * 从 User 实体转换为 DTO（自动过滤敏感信息）
     */
    public static UserInfoDTO fromEntity(User entity) {
        if (entity == null) return null;

        UserInfoDTO dto = new UserInfoDTO();
        dto.setId(entity.getId());
        dto.setNickname(entity.getNickname());
        dto.setAvatar(entity.getAvatar());
        return dto;
    }
}