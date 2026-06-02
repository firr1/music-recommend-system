package com.music.system.service.impl;
import com.music.system.dao.PlayRecordDao;
import com.music.system.dao.impl.PlayRecordDaoImpl;
import com.music.system.entity.PlayRecord;
import com.music.system.service.PlayRecordService;
import java.util.List;

public class PlayRecordServiceImpl implements PlayRecordService {
    private final PlayRecordDao dao=new PlayRecordDaoImpl();

    @Override
    public void play(Integer userId, Integer musicId) {
        dao.addRecord(userId,musicId);
    }

    @Override
    public List<PlayRecord> myRecord(Integer userId) {
        return dao.getRecordByUser(userId);
    }
}