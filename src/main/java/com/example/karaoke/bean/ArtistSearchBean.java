package com.example.karaoke.bean;

import java.io.Serializable;
import java.util.List;

import javax.faces.application.FacesMessage;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ManagedProperty;
import javax.faces.bean.ViewScoped;
import javax.faces.context.FacesContext;

import com.example.karaoke.model.Song;
import com.example.karaoke.service.KaraokeService;

/**
 * 歌手検索画面用のビーン。歌手一覧から選択、または名前で検索する。
 */
@ManagedBean(name = "artistSearchBean")
@ViewScoped
public class ArtistSearchBean implements Serializable {

    private static final long serialVersionUID = 1L;

    @ManagedProperty(value = "#{karaokeService}")
    private KaraokeService service;

    private String keyword;
    private String selectedArtist;
    private List<Song> results;

    public List<String> getArtists() {
        return service.listArtists();
    }

    /** キーワードで歌手の曲を検索する。 */
    public void search() {
        results = service.searchByArtist(keyword);
        selectedArtist = (keyword == null || keyword.trim().isEmpty()) ? null : keyword;
        if (results.isEmpty()) {
            addMessage(FacesMessage.SEVERITY_WARN, "該当する歌手の曲が見つかりませんでした。");
        }
    }

    /** 一覧から歌手を選んでその曲を表示する。 */
    public void selectArtist(String artist) {
        selectedArtist = artist;
        keyword = artist;
        results = service.searchByArtist(artist);
    }

    public void play(Song song) {
        service.play(song);
        addMessage(FacesMessage.SEVERITY_INFO,
                "「" + song.getTitle() + "」を予約しました。");
    }

    private void addMessage(FacesMessage.Severity severity, String text) {
        FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(severity, text, null));
    }

    public String getKeyword() {
        return keyword;
    }

    public void setKeyword(String keyword) {
        this.keyword = keyword;
    }

    public String getSelectedArtist() {
        return selectedArtist;
    }

    public List<Song> getResults() {
        return results;
    }

    public void setService(KaraokeService service) {
        this.service = service;
    }
}
