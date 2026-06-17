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
 * 曲名検索画面用のビーン。
 */
@ManagedBean(name = "songSearchBean")
@ViewScoped
public class SongSearchBean implements Serializable {

    private static final long serialVersionUID = 1L;

    @ManagedProperty(value = "#{karaokeService}")
    private KaraokeService service;

    private String keyword;
    private List<Song> results;

    public void search() {
        results = service.searchByTitle(keyword);
        if (results.isEmpty()) {
            addMessage(FacesMessage.SEVERITY_WARN, "該当する曲が見つかりませんでした。");
        }
    }

    /** 曲を予約（再生）して履歴に追加する。 */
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

    public List<Song> getResults() {
        return results;
    }

    public void setService(KaraokeService service) {
        this.service = service;
    }
}
