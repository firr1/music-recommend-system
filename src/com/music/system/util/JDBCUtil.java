package com.music.system.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * 数据库连接工具类
 * 负责获取MySQL连接、关闭连接，统一管理数据库操作
 */
public class JDBCUtil {
    // 数据库连接地址，固定对应本地库 music_recommend_system
    private static final String URL = "jdbc:mysql://localhost:3306/music_recommend_system?useSSL=false&serverTimezone=UTC";
    // MySQL用户名
    private static final String USER = "root";
    // 【此处修改为你自己的MySQL密码】
    private static final String PASSWORD = "123456";

    /**
     * 获取数据库连接对象
     * @return 连接对象
     */
    public static Connection getConnection() {
        Connection conn = null;
        try {
            // 加载驱动
            Class.forName("com.mysql.cj.jdbc.Driver");
            // 获取连接
            conn = DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
        }
        return conn;
    }

    /**
     * 关闭数据库连接，释放资源
     * @param conn 待关闭的连接
     */
    public static void close(Connection conn) {
        if (conn != null) {
            try {
                conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}