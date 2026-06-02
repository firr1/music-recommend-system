package com.music.system.dao.impl;

import com.music.system.dao.UserDao;
import com.music.system.entity.User;
import com.music.system.util.JDBCUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

/**
 * 用户DAO接口实现类
 * 完成数据库查询操作
 */
public class UserDaoImpl implements UserDao {

    @Override
    public User findByUsername(String username) {
        Connection conn = JDBCUtil.getConnection();
        String sql = "SELECT * FROM user WHERE username = ?";
        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, username);
            ResultSet rs = ps.executeQuery();
            // 遍历查询结果
            if (rs.next()) {
                User user = new User();
                user.setUserId(rs.getInt("user_id"));
                user.setUsername(rs.getString("username"));
                user.setPassword(rs.getString("password"));
                user.setRole(rs.getString("role"));
                return user;
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            // 关闭连接
            JDBCUtil.close(conn);
        }
        return null;
    }
}