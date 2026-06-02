package com.music.system.service.impl;

import com.music.system.dao.UserDao;
import com.music.system.dao.impl.UserDaoImpl;
import com.music.system.entity.User;
import com.music.system.service.UserService;

/**
 * 用户业务逻辑实现类
 * 处理登录校验等核心业务
 */
public class UserServiceImpl implements UserService {
    // 注入DAO对象
    private final UserDao userDao = new UserDaoImpl();

    @Override
    public User login(String username, String password) {
        // 调用数据层查询用户
        User user = userDao.findByUsername(username);
        // 业务判断：用户不存在 / 密码不匹配
        if (user == null) {
            return null;
        }
        if (!user.getPassword().equals(password)) {
            return null;
        }
        return user;
    }
}