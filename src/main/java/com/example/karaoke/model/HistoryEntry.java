package com.example.karaoke.model;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * 歌唱履歴の1件を表すモデル。採点結果を保持できる。
 */
public class HistoryEntry implements Serializable {

    private static final long serialVersionUID = 1L;

    private static final DateTimeFormatter FORMATTER =
            DateTimeFormatter.ofPattern("yyyy/MM/dd HH:mm");

    private final Song song;
    private final LocalDateTime playedAt;
    /** 採点結果（0〜100）。未採点の場合は -1。 */
    private int score;

    public HistoryEntry(Song song, LocalDateTime playedAt) {
        this.song = song;
        this.playedAt = playedAt;
        this.score = -1;
    }

    public Song getSong() {
        return song;
    }

    public LocalDateTime getPlayedAt() {
        return playedAt;
    }

    public String getPlayedAtText() {
        return playedAt.format(FORMATTER);
    }

    public int getScore() {
        return score;
    }

    public void setScore(int score) {
        this.score = score;
    }

    public boolean isScored() {
        return score >= 0;
    }

    /** 採点済みなら点数、未採点なら "未採点" を返す。 */
    public String getScoreText() {
        return isScored() ? score + "点" : "未採点";
    }
}
