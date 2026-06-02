package com.music.system.controller;
import com.music.system.entity.Music;
import com.music.system.service.FavoriteService;
import com.music.system.service.impl.FavoriteServiceImpl;
import java.util.List;

public class FavoriteController {
    private final FavoriteService service=new FavoriteServiceImpl();

    public void add(Integer userId, Integer musicId){
        service.add(userId,musicId);
    }

    public void remove(Integer userId, Integer musicId){
        service.remove(userId,musicId);
    }

    public List<Music> myFav(Integer userId){
        return service.myFav(userId);
    }
}