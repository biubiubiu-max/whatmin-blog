package com.whatmin.front.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.whatmin.front.domain.entity.User;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface UserMapper extends BaseMapper<User> {
    /**
     * 通过邮箱获取用户信息
     *
     * @param userEmail 用户邮箱
     * @return 用户信息
     */
    User getUserByUserEmail(String userEmail);

    /**
     * 通过 OAuth 提供商和 ID 获取用户信息
     *
     * @param oauthProvider
     * @param oauthUserId
     * @return
     */
    User getUserByOAuthProviderAndId(String oauthProvider, String oauthUserId);
}
