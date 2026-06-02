package com.music.system.entity;

public class Music {
    private int musicId;
    private String musicName;
    private String singer;
    private String genre;
    private int status;

    public Music() {}

    public Music(String musicName, String singer, String genre, int status) {
        this.musicName = musicName;
        this.singer = singer;
        this.genre = genre;
        this.status = status;
    }

    public int getMusicId() { return musicId; }
    public void setMusicId(int musicId) { this.musicId = musicId; }
    public String getMusicName() { return musicName; }
    public void setMusicName(String musicName) { this.musicName = musicName; }
    public String getSinger() { return singer; }
    public void setSinger(String singer) { this.singer = singer; }
    public String getGenre() { return genre; }
    public void setGenre(String genre) { this.genre = genre; }
    public int getStatus() { return status; }
    public void setStatus(int status) { this.status = status; }
}