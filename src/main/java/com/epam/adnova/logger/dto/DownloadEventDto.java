package com.epam.adnova.logger.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public class DownloadEventDto {

    @JsonProperty("creative_id")
    private String creativeId;

    @JsonProperty("download_source")
    private String downloadSource;

    @JsonProperty("download_status")
    private String downloadStatus;

    @JsonProperty("download_attempts")
    private Integer downloadAttempts;

    @JsonProperty("download_duration_seconds")
    private Double downloadDurationSeconds;

    @JsonProperty("downloaded_at")
    private String downloadedAt;

    @JsonProperty("last_download_error")
    private String lastDownloadError;

    @JsonProperty("box_video_status")
    private String boxVideoStatus;

    @JsonProperty("sync_batch_at")
    private String syncBatchAt;

    public String getCreativeId() {
        return creativeId;
    }

    public void setCreativeId(String creativeId) {
        this.creativeId = creativeId;
    }

    public String getDownloadSource() {
        return downloadSource;
    }

    public void setDownloadSource(String downloadSource) {
        this.downloadSource = downloadSource;
    }

    public String getDownloadStatus() {
        return downloadStatus;
    }

    public void setDownloadStatus(String downloadStatus) {
        this.downloadStatus = downloadStatus;
    }

    public Integer getDownloadAttempts() {
        return downloadAttempts;
    }

    public void setDownloadAttempts(Integer downloadAttempts) {
        this.downloadAttempts = downloadAttempts;
    }

    public Double getDownloadDurationSeconds() {
        return downloadDurationSeconds;
    }

    public void setDownloadDurationSeconds(Double downloadDurationSeconds) {
        this.downloadDurationSeconds = downloadDurationSeconds;
    }

    public String getDownloadedAt() {
        return downloadedAt;
    }

    public void setDownloadedAt(String downloadedAt) {
        this.downloadedAt = downloadedAt;
    }

    public String getLastDownloadError() {
        return lastDownloadError;
    }

    public void setLastDownloadError(String lastDownloadError) {
        this.lastDownloadError = lastDownloadError;
    }

    public String getBoxVideoStatus() {
        return boxVideoStatus;
    }

    public void setBoxVideoStatus(String boxVideoStatus) {
        this.boxVideoStatus = boxVideoStatus;
    }

    public String getSyncBatchAt() {
        return syncBatchAt;
    }

    public void setSyncBatchAt(String syncBatchAt) {
        this.syncBatchAt = syncBatchAt;
    }
}
