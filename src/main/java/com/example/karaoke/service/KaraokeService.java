package com.example.karaoke.service;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;
import java.util.TreeSet;
import java.util.stream.Collectors;

import javax.faces.bean.ApplicationScoped;
import javax.faces.bean.ManagedBean;

import com.example.karaoke.model.HistoryEntry;
import com.example.karaoke.model.Song;

/**
 * 楽曲カタログと歌唱履歴を管理するアプリケーション全体のサービス。
 * サンプルのためデータはメモリ上に保持する。
 */
@ManagedBean(name = "karaokeService", eager = true)
@ApplicationScoped
public class KaraokeService implements Serializable {

    private static final long serialVersionUID = 1L;

    private final List<Song> catalog = new ArrayList<>();
    private final List<HistoryEntry> history = Collections.synchronizedList(new ArrayList<>());
    private final Random random = new Random();

    public KaraokeService() {
        init();
    }

    private void init() {
        catalog.add(new Song("1234-56", "サンプル・メロディ", "さんぷるめろでぃ", "山田太郎", "J-POP"));
        catalog.add(new Song("2345-67", "夜空のスター", "よぞらのすたー", "山田太郎", "J-POP"));
        catalog.add(new Song("3456-78", "桜のうた", "さくらのうた", "佐藤花子", "バラード"));
        catalog.add(new Song("4567-89", "ひまわりの約束", "ひまわりのやくそく", "佐藤花子", "バラード"));
        catalog.add(new Song("5678-90", "ロックンロール・ナイト", "ろっくんろーるないと", "The Rockers", "ロック"));
        catalog.add(new Song("6789-01", "シティ・ライツ", "してぃらいつ", "The Rockers", "ロック"));
        catalog.add(new Song("7890-12", "アニメ・ヒーロー", "あにめひーろー", "鈴木一郎", "アニメ"));
        catalog.add(new Song("8901-23", "戦士の伝説", "せんしのでんせつ", "鈴木一郎", "アニメ"));
        catalog.add(new Song("9012-34", "演歌の心", "えんかのこころ", "高橋美咲", "演歌"));
        catalog.add(new Song("0123-45", "故郷の風", "ふるさとのかぜ", "高橋美咲", "演歌"));
    }

    /** 曲名（よみがな含む）であいまい検索する。 */
    public List<Song> searchByTitle(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return new ArrayList<>(catalog);
        }
        String key = keyword.trim().toLowerCase();
        return catalog.stream()
                .filter(s -> s.getTitle().toLowerCase().contains(key)
                        || s.getTitleReading().toLowerCase().contains(key))
                .collect(Collectors.toList());
    }

    /** 歌手名であいまい検索する。 */
    public List<Song> searchByArtist(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return new ArrayList<>(catalog);
        }
        String key = keyword.trim().toLowerCase();
        return catalog.stream()
                .filter(s -> s.getArtist().toLowerCase().contains(key))
                .collect(Collectors.toList());
    }

    /** 登録されている歌手名の一覧（重複なし・五十音順）。 */
    public List<String> listArtists() {
        Set<String> artists = new TreeSet<>();
        for (Song s : catalog) {
            artists.add(s.getArtist());
        }
        return new ArrayList<>(artists);
    }

    /** ジャンルの一覧（重複なし・登録順）。 */
    public List<String> listGenres() {
        Set<String> genres = new LinkedHashSet<>();
        for (Song s : catalog) {
            genres.add(s.getGenre());
        }
        return new ArrayList<>(genres);
    }

    public Song findByCode(String code) {
        return catalog.stream()
                .filter(s -> s.getCode().equals(code))
                .findFirst()
                .orElse(null);
    }

    /** 曲を予約（再生）し、履歴に追加する。 */
    public HistoryEntry play(Song song) {
        HistoryEntry entry = new HistoryEntry(song, LocalDateTime.now());
        history.add(0, entry);
        return entry;
    }

    /** 新しい順の歌唱履歴。 */
    public List<HistoryEntry> getHistory() {
        return new ArrayList<>(history);
    }

    public void clearHistory() {
        history.clear();
    }

    /**
     * 採点をシミュレートする。70〜100点の範囲でランダムな点数を返し、
     * 渡された履歴に記録する。
     */
    public int score(HistoryEntry entry) {
        int value = 70 + random.nextInt(31);
        entry.setScore(value);
        return value;
    }

    public List<Song> getCatalog() {
        return new ArrayList<>(catalog);
    }
}
