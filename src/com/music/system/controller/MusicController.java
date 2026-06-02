package com.music.system.controller;

import com.music.system.entity.Music;
import com.music.system.service.MusicService;
import com.music.system.service.impl.MusicServiceImpl;
import java.util.List;

public class MusicController {
    private final MusicService musicService = new MusicServiceImpl();

    public List<Music> showAllMusic() {
        return musicService.showAllMusic();
    }
}