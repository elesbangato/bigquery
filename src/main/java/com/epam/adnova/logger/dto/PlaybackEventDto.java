package com.epam.adnova.logger.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public class PlaybackEventDto {

    @JsonProperty("creative_id")
    private String creativeId;

    @JsonProperty("event_type")
    private String eventType;

    @JsonProperty("event_time")
    private String eventTime;

    @JsonProperty("session_id")
    private String sessionId;

    @JsonProperty("played_duration")
    private Integer playedDuration;

    @JsonProperty("completion_percentage")
    private Double completionPercentage;

    @JsonProperty("event_message")
    private String eventMessage;

    @JsonProperty("sync_batch_at")
    private String syncBatchAt;

    public String getCreativeId() {
        return creativeId;
    }

    public void setCreativeId(String creativeId) {
        this.creativeId = creativeId;
    }

    public String getEventType() {
        return eventType;
    }

    public void setEventType(String eventType) {
        this.eventType = eventType;
    }

    public String getEventTime() {
        return eventTime;
    }

    public void setEventTime(String eventTime) {
        this.eventTime = eventTime;
    }

    public String getSessionId() {
        return sessionId;
    }

    public void setSessionId(String sessionId) {
        this.sessionId = sessionId;
    }

    public Integer getPlayedDuration() {
        return playedDuration;
    }

    public void setPlayedDuration(Integer playedDuration) {
        this.playedDuration = playedDuration;
    }

    public Double getCompletionPercentage() {
        return completionPercentage;
    }

    public void setCompletionPercentage(Double completionPercentage) {
        this.completionPercentage = completionPercentage;
    }

    public String getEventMessage() {
        return eventMessage;
    }

    public void setEventMessage(String eventMessage) {
        this.eventMessage = eventMessage;
    }

    public String getSyncBatchAt() {
        return syncBatchAt;
    }

    public void setSyncBatchAt(String syncBatchAt) {
        this.syncBatchAt = syncBatchAt;
    }
}
