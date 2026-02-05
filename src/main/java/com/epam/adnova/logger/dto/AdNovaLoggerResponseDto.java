package com.epam.adnova.logger.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

public class AdNovaLoggerResponseDto {

    private String message;

    @JsonProperty("store_id")
    private String storeId;

    @JsonProperty("screen_id")
    private String screenId;

    @JsonProperty("sync_batch_at")
    private String syncBatchAt;

    @JsonProperty("playback_events")
    private List<PlaybackEventResponseDto> playbackEvents;

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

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

    public List<PlaybackEventResponseDto> getPlaybackEvents() {
        return playbackEvents;
    }

    public void setPlaybackEvents(List<PlaybackEventResponseDto> playbackEvents) {
        this.playbackEvents = playbackEvents;
    }
}
