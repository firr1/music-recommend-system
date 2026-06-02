package com.music.system.controller;
import com.music.system.entity.Music;
import com.music.system.service.RecommendService;
import com.music.system.service.impl.RecommendServiceImpl;
import java.util.List;

public class RecommendController {
    private final RecommendService service=new RecommendServiceImpl();

    public List<Music> hot(){
        return service.hot();
    }

    public List<Music> personal(Integer userId){
        return service.personal(userId);
    }
}