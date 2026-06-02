package com.music.system.dao;
import com.music.system.entity.Music;
import java.util.List;

public interface FavoriteDao {
    void addFav(Integer userId, Integer musicId);
    void delFav(Integer userId, Integer musicId);
    List<Music> getFavByUser(Integer userId);
    boolean isFav(Integer userId, Integer musicId);
}