package com.music.system.dao;
import com.music.system.entity.PlayRecord;
import java.util.List;

public interface PlayRecordDao {
    void addRecord(Integer userId, Integer musicId);
    List<PlayRecord> getRecordByUser(Integer userId);
}
