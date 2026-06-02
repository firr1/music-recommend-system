package com.music.system.dao.impl;
import com.music.system.dao.PlayRecordDao;
import com.music.system.entity.PlayRecord;
import com.music.system.util.JDBCUtil;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class PlayRecordDaoImpl implements PlayRecordDao {
    @Override
    public void addRecord(Integer userId, Integer musicId) {
        Connection conn = JDBCUtil.getConnection();
        String sql = "INSERT INTO play_record(user_id,music_id) VALUES(?,?)";
        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1,userId);
            ps.setInt(2,musicId);
            ps.executeUpdate();
        }catch (Exception e){e.printStackTrace();}
        finally {JDBCUtil.close(conn);}
    }

    @Override
    public List<PlayRecord> getRecordByUser(Integer userId) {
        List<PlayRecord> list=new ArrayList<>();
        Connection conn=JDBCUtil.getConnection();
        String sql="SELECT * FROM play_record WHERE user_id=?";
        try{
            PreparedStatement ps=conn.prepareStatement(sql);
            ps.setInt(1,userId);
            ResultSet rs=ps.executeQuery();
            while(rs.next()){
                PlayRecord pr=new PlayRecord();
                pr.setId(rs.getInt("id"));
                pr.setUserId(rs.getInt("user_id"));
                pr.setMusicId(rs.getInt("music_id"));
                pr.setPlayTime(rs.getTimestamp("play_time"));
                list.add(pr);
            }
        }catch (Exception e){e.printStackTrace();}
        finally {JDBCUtil.close(conn);}
        return list;
    }
}