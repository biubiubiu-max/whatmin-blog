package com.whatmin.front.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.whatmin.front.domain.entity.User;
import com.whatmin.front.mapper.UserMapper;
import com.whatmin.front.service.IUserService;
import org.springframework.stereotype.Service;


@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements IUserService {
    private final UserMapper userMapper;

    protected UserServiceImpl(UserMapper userMapper) {
        this.userMapper = userMapper;
    }

    @Override
    public void loginByGithub(String code) {
        String accessTokenUrl = "https://github.com/login/oauth/access_token";
        String userUrl = "https://api.github.com/user";
    }

    @Override
    public User getUserByNickname(String nickname) {
        return this.baseMapper.selectOne(new QueryWrapper<User>().eq("nickname", nickname));
    }
}
