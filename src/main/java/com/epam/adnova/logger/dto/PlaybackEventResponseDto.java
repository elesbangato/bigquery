package com.epam.adnova.logger.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public class PlaybackEventResponseDto {

    @JsonProperty("creative_id")
    private String creativeId;

    @JsonProperty("event_type")
    private String eventType;

    @JsonProperty("event_time")
    private String eventTime;

    @JsonProperty("session_id")
    private String sessionId;

    @JsonProperty("synced_at")
    private String syncedAt;

    public PlaybackEventResponseDto(String creativeId, String eventType, String eventTime, String sessionId, String syncedAt) {
        this.creativeId = creativeId;
        this.eventType = eventType;
        this.eventTime = eventTime;
        this.sessionId = sessionId;
        this.syncedAt = syncedAt;
    }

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

    public String getSyncedAt() {
        return syncedAt;
    }

    public void setSyncedAt(String syncedAt) {
        this.syncedAt = syncedAt;
    }
}
