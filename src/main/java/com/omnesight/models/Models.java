package com.omnesight.models;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import java.util.Map;

public final class Models {
    private Models() {}

    // --- Hackmalim & Engines ---
    public record EngineRequest(
        @JsonProperty("engine_type") String engineType,
        @JsonProperty("model_id") String modelId,
        @JsonProperty("input_data") Map<String, Object> inputData,
        @JsonProperty("parameters") Map<String, Object> parameters
    ) {}

    public record EngineResult(
        @JsonProperty("engine_id") String engineId,
        @JsonProperty("status") String status,
        @JsonProperty("result") Map<String, Object> result,
        @JsonProperty("executed_at") String executedAt,
        @JsonProperty("duration_ms") double durationMs
    ) {}

    public record EngineListItem(
        @JsonProperty("engine_id") String engineId,
        @JsonProperty("engine_type") String engineType,
        @JsonProperty("status") String status,
        @JsonProperty("created_at") String createdAt
    ) {}

    // --- Sandalfon ---
    public record SandalfonQuery(
        @JsonProperty("query_type") String queryType,
        @JsonProperty("context") Map<String, Object> context,
        @JsonProperty("parameters") Map<String, Object> parameters
    ) {}

    public record SandalfonResult(
        @JsonProperty("query_id") String queryId,
        @JsonProperty("decision") String decision,
        @JsonProperty("confidence") double confidence,
        @JsonProperty("reasoning") String reasoning,
        @JsonProperty("metadata") Map<String, Object> metadata,
        @JsonProperty("timestamp") String timestamp
    ) {}

    // --- Telemetry ---
    public record TelemetryEvent(
        @JsonProperty("event_type") String eventType,
        @JsonProperty("source") String source,
        @JsonProperty("timestamp") String timestamp,
        @JsonProperty("payload") Map<String, Object> payload,
        @JsonProperty("tags") Map<String, String> tags
    ) {}

    public record TelemetryIngestResponse(
        @JsonProperty("accepted") int accepted,
        @JsonProperty("rejected") int rejected,
        @JsonProperty("stream_id") String streamId,
        @JsonProperty("timestamp") String timestamp
    ) {}

    public record TelemetryQuery(
        @JsonProperty("source") String source,
        @JsonProperty("event_type") String eventType,
        @JsonProperty("from") String from,
        @JsonProperty("to") String to,
        @JsonProperty("limit") Integer limit
    ) {}

    public record TelemetryRecord(
        @JsonProperty("event_id") String eventId,
        @JsonProperty("event_type") String eventType,
        @JsonProperty("source") String source,
        @JsonProperty("timestamp") String timestamp,
        @JsonProperty("payload") Map<String, Object> payload
    ) {}

    // --- Reconciliation ---
    public record DateRange(
        @JsonProperty("from") String from,
        @JsonProperty("to") String to
    ) {}

    public record ReconciliationRequest(
        @JsonProperty("source_ledger") String sourceLedger,
        @JsonProperty("target_ledger") String targetLedger,
        @JsonProperty("date_range") DateRange dateRange,
        @JsonProperty("filters") Map<String, Object> filters
    ) {}

    public record Discrepancy(
        @JsonProperty("discrepancy_id") String discrepancyId,
        @JsonProperty("type") String type,
        @JsonProperty("source_amount") double sourceAmount,
        @JsonProperty("target_amount") double targetAmount,
        @JsonProperty("difference") double difference,
        @JsonProperty("currency") String currency,
        @JsonProperty("status") String status,
        @JsonProperty("detected_at") String detectedAt
    ) {}

    public record ReconciliationResponse(
        @JsonProperty("discrepancies") List<Discrepancy> discrepancies
    ) {}

    public record ReconciliationStatus(
        @JsonProperty("reconciliation_id") String reconciliationId,
        @JsonProperty("status") String status,
        @JsonProperty("progress") int progress,
        @JsonProperty("discrepancy_count") int discrepancyCount,
        @JsonProperty("started_at") String startedAt,
        @JsonProperty("completed_at") String completedAt
    ) {}

    // --- Actions (Supervised Action Protocol) ---
    public record ActionRequest(
        @JsonProperty("action_type") String actionType,
        @JsonProperty("description") String description,
        @JsonProperty("parameters") Map<String, Object> parameters,
        @JsonProperty("requester_id") String requesterId
    ) {}

    public record ActionResult(
        @JsonProperty("action_id") String actionId,
        @JsonProperty("status") String status,
        @JsonProperty("approved_by") String approvedBy,
        @JsonProperty("executed_at") String executedAt
    ) {}

    public record ActionStatus(
        @JsonProperty("action_id") String actionId,
        @JsonProperty("status") String status,
        @JsonProperty("created_at") String createdAt,
        @JsonProperty("reviewed_at") String reviewedAt,
        @JsonProperty("reviewed_by") String reviewedBy
    ) {}
}
