package com.music.system.entity;

/**
 * 用户实体类，对应数据库 user 数据表
 */
public class User {
    // 用户ID
    private int userId;
    // 用户名
    private String username;
    // 密码
    private String password;
    // 角色
    private String role;

    // 无参构造方法
    public User() {}

    // 有参构造方法
    public User(String username, String password, String role) {
        this.username = username;
        this.password = password;
        this.role = role;
    }

    // getter 和 setter 方法
    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }
}