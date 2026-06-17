package com.example.karaoke.bean;

import java.io.Serializable;
import java.util.List;

import javax.faces.application.FacesMessage;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ManagedProperty;
import javax.faces.bean.RequestScoped;
import javax.faces.context.FacesContext;

import com.example.karaoke.model.HistoryEntry;
import com.example.karaoke.service.KaraokeService;

/**
 * 歌唱履歴画面用のビーン。
 */
@ManagedBean(name = "historyBean")
@RequestScoped
public class HistoryBean implements Serializable {

    private static final long serialVersionUID = 1L;

    @ManagedProperty(value = "#{karaokeService}")
    private KaraokeService service;

    public List<HistoryEntry> getHistory() {
        return service.getHistory();
    }

    public boolean isHistoryEmpty() {
        return service.getHistory().isEmpty();
    }

    public void clear() {
        service.clearHistory();
        FacesContext.getCurrentInstance().addMessage(null,
                new FacesMessage(FacesMessage.SEVERITY_INFO, "履歴をクリアしました。", null));
    }

    public void setService(KaraokeService service) {
        this.service = service;
    }
}
