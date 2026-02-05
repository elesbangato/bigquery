package com.epam.adnova.logger.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

public class AdNovaLoggerRequestDto {

    @JsonProperty("store_id")
    private String storeId;

    @JsonProperty("screen_id")
    private String screenId;

    @JsonProperty("sync_batch_at")
    private String syncBatchAt;

    @JsonProperty("playback_events")
    private List<PlaybackEventDto> playbackEvents;

    @JsonProperty("download_events")
    private List<DownloadEventDto> downloadEvents;

    @JsonProperty("retry_sync_events")
    private List<RetrySyncEventDto> retrySyncEvents;

    public String getStoreId() {
        return storeId;
    }

    public void setStoreId(String storeId) {
        this.storeId = storeId;
    }

    public String getScreenId() {
        return screenId;
    }

    public void setScreenId(String screenId) {
        this.screenId = screenId;
    }

    public String getSyncBatchAt() {
        return syncBatchAt;
    }

    public void setSyncBatchAt(String syncBatchAt) {
        this.syncBatchAt = syncBatchAt;
    }

    public List<PlaybackEventDto> getPlaybackEvents() {
        return playbackEvents;
    }

    public void setPlaybackEvents(List<PlaybackEventDto> playbackEvents) {
        this.playbackEvents = playbackEvents;
    }

    public List<DownloadEventDto> getDownloadEvents() {
        return downloadEvents;
    }

    public void setDownloadEvents(List<DownloadEventDto> downloadEvents) {
        this.downloadEvents = downloadEvents;
    }

    public List<RetrySyncEventDto> getRetrySyncEvents() {
        return retrySyncEvents;
    }

    public void setRetrySyncEvents(List<RetrySyncEventDto> retrySyncEvents) {
        this.retrySyncEvents = retrySyncEvents;
    }
}
