package com.music.system.service.impl;
import com.music.system.dao.FavoriteDao;
import com.music.system.dao.impl.FavoriteDaoImpl;
import com.music.system.entity.Music;
import com.music.system.service.FavoriteService;
import java.util.List;

public class FavoriteServiceImpl implements FavoriteService {
    private final FavoriteDao dao=new FavoriteDaoImpl();

    @Override
    public void add(Integer userId, Integer musicId) {
        if(!dao.isFav(userId,musicId)) dao.addFav(userId,musicId);
    }

    @Override
    public void remove(Integer userId, Integer musicId) {
        if(dao.isFav(userId,musicId)) dao.delFav(userId,musicId);
    }

    @Override
    public List<Music> myFav(Integer userId) {
        return dao.getFavByUser(userId);
    }

    @Override
    public boolean check(Integer userId, Integer musicId) {
        return dao.isFav(userId,musicId);
    }
}