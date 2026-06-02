package com.music.system.dao.impl;

import com.music.system.dao.MusicDao;
import com.music.system.entity.Music;
import com.music.system.util.JDBCUtil;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class MusicDaoImpl implements MusicDao {
    @Override
    public List<Music> findAllMusic() {
        List<Music> list = new ArrayList<>();
        Connection conn = JDBCUtil.getConnection();
        String sql = "SELECT * FROM music";

        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Music m = new Music();
                m.setMusicId(rs.getInt("music_id"));
                m.setMusicName(rs.getString("music_name"));
                m.setSinger(rs.getString("singer"));
                m.setGenre(rs.getString("genre"));
                m.setStatus(rs.getInt("status"));
                list.add(m);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            JDBCUtil.close(conn);
        }
        return list;
    }
}