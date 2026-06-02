package com.music.system.dao;

import com.music.system.entity.User;

/**
 * 用户数据访问接口
 * 定义数据库操作规范
 */
public interface UserDao {
    /**
     * 根据用户名查询用户（登录查询）
     * @param username 用户名
     * @return 查询到的用户对象
     */
    User findByUsername(String username);
}