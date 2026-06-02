package com.music.system.service.impl;

import com.music.system.dao.MusicDao;
import com.music.system.dao.impl.MusicDaoImpl;
import com.music.system.entity.Music;
import com.music.system.service.MusicService;
import java.util.List;

public class MusicServiceImpl implements MusicService {
    private final MusicDao musicDao = new MusicDaoImpl();

    @Override
    public List<Music> showAllMusic() {
        return musicDao.findAllMusic();
    }
}