package com.music.system.service;
import com.music.system.entity.Music;
import java.util.List;

public interface RecommendService {
    List<Music> hot();          // 热门
    List<Music> personal(Integer userId); // 个性化
}
