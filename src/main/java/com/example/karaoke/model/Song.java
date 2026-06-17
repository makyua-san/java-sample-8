package com.example.karaoke.model;

import java.io.Serializable;

/**
 * カラオケの楽曲を表すモデル。
 */
public class Song implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 曲番号（デンモクで入力する番号） */
    private final String code;
    /** 曲名 */
    private final String title;
    /** よみがな（曲名の検索用） */
    private final String titleReading;
    /** 歌手名 */
    private final String artist;
    /** ジャンル */
    private final String genre;

    public Song(String code, String title, String titleReading, String artist, String genre) {
        this.code = code;
        this.title = title;
        this.titleReading = titleReading;
        this.artist = artist;
        this.genre = genre;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getTitleReading() {
        return titleReading;
    }

    public String getArtist() {
        return artist;
    }

    public String getGenre() {
        return genre;
    }
}
