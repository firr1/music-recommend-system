package com.music.system.entity;
import java.util.Date;

public class PlayRecord {
    private Integer id;
    private Integer userId;
    private Integer musicId;
    private Date playTime;

    public PlayRecord() {}

    public PlayRecord(Integer userId, Integer musicId) {
        this.userId = userId;
        this.musicId = musicId;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getUserId() {
        return userId;
    }

    public void setUserId(Integer userId) {
        this.userId = userId;
    }

    public Integer getMusicId() {
        return musicId;
    }

    public void setMusicId(Integer musicId) {
        this.musicId = musicId;
    }

    public Date getPlayTime() {
        return playTime;
    }

    public void setPlayTime(Date playTime) {
        this.playTime = playTime;
    }
}