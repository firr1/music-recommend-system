package com.music.system.service.impl;
import com.music.system.dao.MusicDao;
import com.music.system.dao.impl.MusicDaoImpl;
import com.music.system.entity.Music;
import com.music.system.service.RecommendService;
import java.util.*;
import java.util.stream.Collectors;

public class RecommendServiceImpl implements RecommendService {
    private final MusicDao musicDao=new MusicDaoImpl();

    @Override
    public List<Music> hot() {
        return musicDao.findAllMusic().stream().limit(5).collect(Collectors.toList());
    }

    @Override
    public List<Music> personal(Integer userId) {
        // 简单版：随机+热门，作业足够
        List<Music> all=musicDao.findAllMusic();
        Collections.shuffle(all);
        return all.stream().limit(5).collect(Collectors.toList());
    }
}