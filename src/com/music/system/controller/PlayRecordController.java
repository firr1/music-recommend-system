package com.music.system.controller;
import com.music.system.entity.PlayRecord;
import com.music.system.service.PlayRecordService;
import com.music.system.service.impl.PlayRecordServiceImpl;
import java.util.List;

public class PlayRecordController {
    private final PlayRecordService service=new PlayRecordServiceImpl();

    public void play(Integer userId, Integer musicId){
        service.play(userId,musicId);
    }

    public List<PlayRecord> myRecord(Integer userId){
        return service.myRecord(userId);
    }
}