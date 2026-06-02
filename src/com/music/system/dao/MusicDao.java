package com.music.system.dao;

import com.music.system.entity.Music;
import java.util.List;

public interface MusicDao {
    List<Music> findAllMusic();
}