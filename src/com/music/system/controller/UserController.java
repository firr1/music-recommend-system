package com.music.system.controller;

import com.music.system.entity.User;
import com.music.system.service.UserService;
import com.music.system.service.impl.UserServiceImpl;

/**
 * 控制层：接收用户请求，调用业务层
 */
public class UserController {
    private final UserService userService = new UserServiceImpl();

    /**
     * 登录入口方法
     */
    public User login(String username, String password) {
        return userService.login(username, password);
    }
}