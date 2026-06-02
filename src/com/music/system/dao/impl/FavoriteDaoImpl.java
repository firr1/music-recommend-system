package com.music.system.dao.impl;
import com.music.system.dao.FavoriteDao;
import com.music.system.entity.Music;
import com.music.system.util.JDBCUtil;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class FavoriteDaoImpl implements FavoriteDao {
    @Override
    public void addFav(Integer userId, Integer musicId) {
        Connection conn=JDBCUtil.getConnection();
        String sql="INSERT INTO favorite(user_id,music_id) VALUES(?,?)";
        try{
            PreparedStatement ps=conn.prepareStatement(sql);
            ps.setInt(1,userId);
            ps.setInt(2,musicId);
            ps.executeUpdate();
        }catch (Exception e){e.printStackTrace();}
        finally {JDBCUtil.close(conn);}
    }

    @Override
    public void delFav(Integer userId, Integer musicId) {
        Connection conn=JDBCUtil.getConnection();
        String sql="DELETE FROM favorite WHERE user_id=? AND music_id=?";
        try{
            PreparedStatement ps=conn.prepareStatement(sql);
            ps.setInt(1,userId);
            ps.setInt(2,musicId);
            ps.executeUpdate();
        }catch (Exception e){e.printStackTrace();}
        finally {JDBCUtil.close(conn);}
    }

    @Override
    public List<Music> getFavByUser(Integer userId) {
        List<Music> list=new ArrayList<>();
        Connection conn=JDBCUtil.getConnection();
        String sql="SELECT m.* FROM favorite f JOIN music m ON f.music_id=m.music_id WHERE f.user_id=?";
        try{
            PreparedStatement ps=conn.prepareStatement(sql);
            ps.setInt(1,userId);
            ResultSet rs=ps.executeQuery();
            while(rs.next()){
                Music m=new Music();
                m.setMusicId(rs.getInt("music_id"));
                m.setMusicName(rs.getString("music_name"));
                m.setSinger(rs.getString("singer"));
                m.setGenre(rs.getString("genre"));
                list.add(m);
            }
        }catch (Exception e){e.printStackTrace();}
        finally {JDBCUtil.close(conn);}
        return list;
    }

    @Override
    public boolean isFav(Integer userId, Integer musicId) {
        Connection conn=JDBCUtil.getConnection();
        String sql="SELECT * FROM favorite WHERE user_id=? AND music_id=?";
        try{
            PreparedStatement ps=conn.prepareStatement(sql);
            ps.setInt(1,userId);
            ps.setInt(2,musicId);
            ResultSet rs=ps.executeQuery();
            return rs.next();
        }catch (Exception e){e.printStackTrace();}
        finally {JDBCUtil.close(conn);}
        return false;
    }
}