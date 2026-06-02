package com.music.system.service;
import com.music.system.entity.PlayRecord;
import java.util.List;

public interface PlayRecordService {
    void play(Integer userId, Integer musicId);
    List<PlayRecord> myRecord(Integer userId);
}