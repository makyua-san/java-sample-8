package com.example.karaoke.bean;

import java.io.Serializable;
import java.util.List;

import javax.faces.application.FacesMessage;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ManagedProperty;
import javax.faces.bean.ViewScoped;
import javax.faces.context.FacesContext;

import com.example.karaoke.model.HistoryEntry;
import com.example.karaoke.service.KaraokeService;

/**
 * 採点画面用のビーン。歌唱履歴の曲を採点する。
 */
@ManagedBean(name = "scoreBean")
@ViewScoped
public class ScoreBean implements Serializable {

    private static final long serialVersionUID = 1L;

    @ManagedProperty(value = "#{karaokeService}")
    private KaraokeService service;

    private HistoryEntry lastScored;

    public List<HistoryEntry> getHistory() {
        return service.getHistory();
    }

    public boolean isHistoryEmpty() {
        return service.getHistory().isEmpty();
    }

    /** 指定された履歴を採点する。 */
    public void score(HistoryEntry entry) {
        int value = service.score(entry);
        lastScored = entry;
        FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(
                FacesMessage.SEVERITY_INFO,
                "「" + entry.getSong().getTitle() + "」の採点結果: " + value + "点（" + rank(value) + "）",
                null));
    }

    /** 点数からランクを判定する。 */
    public String rank(int score) {
        if (score >= 95) {
            return "パーフェクト！";
        } else if (score >= 90) {
            return "ゴールド";
        } else if (score >= 80) {
            return "シルバー";
        } else {
            return "ブロンズ";
        }
    }

    public HistoryEntry getLastScored() {
        return lastScored;
    }

    public void setService(KaraokeService service) {
        this.service = service;
    }
}
