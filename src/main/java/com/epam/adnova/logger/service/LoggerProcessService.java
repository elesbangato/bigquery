package com.epam.adnova.logger.service;

import com.epam.adnova.logger.dto.AdNovaLoggerRequestDto;
import com.epam.adnova.logger.dto.DownloadEventDto;
import com.epam.adnova.logger.dto.PlaybackEventDto;
import com.epam.adnova.logger.dto.PlaybackEventResponseDto;
import com.epam.adnova.logger.dto.RetrySyncEventDto;
import com.google.api.core.ApiFuture;
import com.google.cloud.bigquery.storage.v1.AppendRowsResponse;
import com.google.cloud.bigquery.storage.v1.BigQueryWriteClient;
import com.google.cloud.bigquery.storage.v1.JsonStreamWriter;
import com.google.cloud.bigquery.storage.v1.TableName;
import org.json.JSONArray;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

@Service
public class LoggerProcessService {

    private final BigQueryWriteClient bigQueryWriteClient;

    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss");

    @Value("${bq.project-id}")
    private String projectId;

    @Value("${bq.dataset-name}")
    private String datasetName;

    @Value("${bq.table-playback}")
    private String tablePlayback;

    @Value("${bq.table-download}")
    private String tableDownload;

    @Value("${bq.table-retry}")
    private String tableRetry;

    public LoggerProcessService(BigQueryWriteClient bigQueryWriteClient) {
        this.bigQueryWriteClient = bigQueryWriteClient;
    }

    public List<PlaybackEventResponseDto> process(AdNovaLoggerRequestDto request) throws Exception {
        List<PlaybackEventResponseDto> playbackResponses = new ArrayList<>();

        if (request.getPlaybackEvents() != null && !request.getPlaybackEvents().isEmpty()) {
            playbackResponses = insertPlaybackEvents(request);
        }

        if (request.getDownloadEvents() != null && !request.getDownloadEvents().isEmpty()) {
            insertDownloadEvents(request);
        }

        if (request.getRetrySyncEvents() != null && !request.getRetrySyncEvents().isEmpty()) {
            insertRetrySyncEvents(request);
        }

        return playbackResponses;
    }

    private List<PlaybackEventResponseDto> insertPlaybackEvents(AdNovaLoggerRequestDto request) throws Exception {
        TableName tableName = TableName.of(projectId, datasetName, tablePlayback);
        List<PlaybackEventResponseDto> responses = new ArrayList<>();
        String syncedAt = Instant.now().toString();
        long syncedAtMicros = nowMicroseconds();

        try (JsonStreamWriter writer = JsonStreamWriter.newBuilder(tableName.toString(), bigQueryWriteClient).build()) {
            JSONArray jsonArray = new JSONArray();
            for (PlaybackEventDto event : request.getPlaybackEvents()) {
                JSONObject row = new JSONObject();
                putIfNotNull(row, "store_id", request.getStoreId());
                putIfNotNull(row, "screen_id", request.getScreenId());
                putIfNotNull(row, "creative_id", event.getCreativeId());
                putIfNotNull(row, "event_type", event.getEventType());
                putTimestamp(row, "event_time", event.getEventTime());
                putIfNotNull(row, "session_id", event.getSessionId());
                putIfNotNull(row, "played_duration", event.getPlayedDuration());
                putNumericAsString(row, "completion_percentage", event.getCompletionPercentage());
                putIfNotNull(row, "event_message", event.getEventMessage());
                row.put("synced_at", syncedAtMicros);
                putTimestamp(row, "sync_batch_at", event.getSyncBatchAt());
                jsonArray.put(row);

                responses.add(new PlaybackEventResponseDto(
                        event.getCreativeId(),
                        event.getEventType(),
                        event.getEventTime(),
                        event.getSessionId(),
                        syncedAt
                ));
            }

            appendAndValidate(writer, jsonArray);
        }

        return responses;
    }

    private void insertDownloadEvents(AdNovaLoggerRequestDto request) throws Exception {
        TableName tableName = TableName.of(projectId, datasetName, tableDownload);

        try (JsonStreamWriter writer = JsonStreamWriter.newBuilder(tableName.toString(), bigQueryWriteClient).build()) {
            JSONArray jsonArray = new JSONArray();
            for (DownloadEventDto event : request.getDownloadEvents()) {
                JSONObject row = new JSONObject();
                putIfNotNull(row, "creative_id", event.getCreativeId());
                putIfNotNull(row, "download_source", event.getDownloadSource());
                putIfNotNull(row, "download_status", event.getDownloadStatus());
                putIfNotNull(row, "download_attempts", event.getDownloadAttempts());
                putNumericAsString(row, "download_duration_seconds", event.getDownloadDurationSeconds());
                putTimestamp(row, "downloaded_at", event.getDownloadedAt());
                putIfNotNull(row, "last_download_error", event.getLastDownloadError());
                putIfNotNull(row, "box_video_status", event.getBoxVideoStatus());
                row.put("synced_at", nowMicroseconds());
                putTimestamp(row, "sync_batch_at", event.getSyncBatchAt());
                jsonArray.put(row);
            }

            appendAndValidate(writer, jsonArray);
        }
    }

    private void insertRetrySyncEvents(AdNovaLoggerRequestDto request) throws Exception {
        TableName tableName = TableName.of(projectId, datasetName, tableRetry);

        try (JsonStreamWriter writer = JsonStreamWriter.newBuilder(tableName.toString(), bigQueryWriteClient).build()) {
            JSONArray jsonArray = new JSONArray();
            for (RetrySyncEventDto event : request.getRetrySyncEvents()) {
                JSONObject row = new JSONObject();
                putTimestamp(row, "event_time", event.getEventTime());
                putIfNotNull(row, "store_id", request.getStoreId());
                putIfNotNull(row, "event_message", event.getEventMessage());
                row.put("synced_at", nowMicroseconds());
                putTimestamp(row, "sync_batch_at", event.getSyncBatchAt());
                jsonArray.put(row);
            }

            appendAndValidate(writer, jsonArray);
        }
    }

    private void appendAndValidate(JsonStreamWriter writer, JSONArray jsonArray) throws Exception {
        ApiFuture<AppendRowsResponse> future = writer.append(jsonArray);
        AppendRowsResponse response = future.get();
        if (response.hasError()) {
            throw new Exception("Error al insertar en BigQuery: " + response.getError().getMessage());
        }
    }

    private long nowMicroseconds() {
        Instant now = Instant.now();
        return now.getEpochSecond() * 1_000_000 + now.getNano() / 1_000;
    }

    private long toMicroseconds(String timestamp) {
        LocalDateTime ldt = LocalDateTime.parse(timestamp, FORMATTER);
        return ldt.toInstant(ZoneOffset.UTC).toEpochMilli() * 1000;
    }

    private void putTimestamp(JSONObject row, String key, String value) {
        if (value != null) {
            row.put(key, toMicroseconds(value));
        }
    }

    private void putIfNotNull(JSONObject row, String key, Object value) {
        if (value != null) {
            row.put(key, value);
        }
    }

    private void putNumericAsString(JSONObject row, String key, Double value) {
        if (value != null) {
            row.put(key, value.toString());
        }
    }
}
