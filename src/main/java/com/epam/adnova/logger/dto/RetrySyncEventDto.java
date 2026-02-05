package com.epam.adnova.logger.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public class RetrySyncEventDto {

    @JsonProperty("event_time")
    private String eventTime;

    @JsonProperty("event_message")
    private String eventMessage;

    @JsonProperty("sync_batch_at")
    private String syncBatchAt;

    public String getEventTime() {
        return eventTime;
    }

    public void setEventTime(String eventTime) {
        this.eventTime = eventTime;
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
