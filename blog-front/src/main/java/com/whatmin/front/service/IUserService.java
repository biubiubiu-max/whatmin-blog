package com.whatmin.front.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.whatmin.front.domain.entity.User;

public interface IUserService extends IService<User> {

    void loginByGithub(String code);

    User getUserByNickname(String nickname);
}

