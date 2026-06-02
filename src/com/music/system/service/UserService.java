package com.music.system.service;

import com.music.system.entity.User;

/**
 * 用户业务逻辑接口
 */
public interface UserService {
    /**
     * 登录业务校验
     * @param username 用户名
     * @param password 密码
     * @return 验证通过返回用户对象，失败返回null
     */
    User login(String username, String password);
}