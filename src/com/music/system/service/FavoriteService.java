package com.music.system.service;
import com.music.system.entity.Music;
import java.util.List;

public interface FavoriteService {
    void add(Integer userId, Integer musicId);
    void remove(Integer userId, Integer musicId);
    List<Music> myFav(Integer userId);
    boolean check(Integer userId, Integer musicId);
}