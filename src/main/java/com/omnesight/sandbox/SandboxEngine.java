package com.omnesight.sandbox;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.omnesight.errors.OmnesightException;

import java.time.Instant;
import java.util.*;

public class SandboxEngine {
    private final ObjectMapper mapper = new ObjectMapper();

    public <T> T handle(String method, String path, Object body, Class<T> responseClass) {
        Object responseObj;

        if ("POST".equals(method) && path.endsWith("/engines/run")) {
            Map<String, Object> res = new HashMap<>();
            res.put("prediction", List.of(4.0, 5.0, 6.0));
            res.put("confidence", 0.95);
            res.put("model", "arima-v2-sandbox");

            Map<String, Object> data = new HashMap<>();
            data.put("engine_id", "sandbox-engine-001");
            data.put("status", "completed");
            data.put("result", res);
            data.put("executed_at", Instant.now().toString());
            data.put("duration_ms", 42.5);
            responseObj = data;

        } else if ("GET".equals(method) && path.endsWith("/engines")) {
            responseObj = List.of(
                Map.of("engine_id", "sandbox-engine-001", "engine_type", "forecast", "status", "ready", "created_at", "2025-01-15T10:00:00Z"),
                Map.of("engine_id", "sandbox-engine-002", "engine_type", "anomaly_detection", "status", "ready", "created_at", "2025-01-16T08:30:00Z")
            );

        } else if ("POST".equals(method) && path.endsWith("/sandalfon/query")) {
            Map<String, Object> data = new HashMap<>();
            data.put("query_id", "sandbox-query-001");
            data.put("decision", "approve");
            data.put("confidence", 0.92);
            data.put("reasoning", "Sandbox deterministic decision - all governance checks passed.");
            data.put("metadata", Map.of("policy_version", "2.1.0", "rules_evaluated", 12));
            data.put("timestamp", Instant.now().toString());
            responseObj = data;

        } else if ("POST".equals(method) && path.endsWith("/telemetry/ingest")) {
            int accepted = 1;
            if (body instanceof Map<?, ?> m && m.containsKey("events") && m.get("events") instanceof List<?> list) {
                accepted = list.size();
            }
            Map<String, Object> data = new HashMap<>();
            data.put("accepted", accepted);
            data.put("rejected", 0);
            data.put("stream_id", "sandbox-stream-001");
            data.put("timestamp", Instant.now().toString());
            responseObj = data;

        } else if ("POST".equals(method) && path.endsWith("/telemetry/query")) {
            responseObj = List.of(
                Map.of("event_id", "sandbox-evt-001", "event_type", "temperature", "source", "sensor-01", "timestamp", Instant.now().toString(), "payload", Map.of("value", 72.5)),
                Map.of("event_id", "sandbox-evt-002", "event_type", "pressure", "source", "sensor-02", "timestamp", Instant.now().toString(), "payload", Map.of("value", 14.7))
            );

        } else if ("POST".equals(method) && path.endsWith("/reconciliation/scan")) {
            Map<String, Object> disc = new HashMap<>();
            disc.put("discrepancy_id", "sandbox-disc-001");
            disc.put("type", "amount_mismatch");
            disc.put("source_amount", 10000.00);
            disc.put("target_amount", 9850.00);
            disc.put("difference", 150.00);
            disc.put("currency", "XOF");
            disc.put("status", "detected");
            disc.put("detected_at", Instant.now().toString());

            responseObj = Map.of("discrepancies", List.of(disc));

        } else if ("GET".equals(method) && path.contains("/reconciliation/")) {
            Map<String, Object> data = new HashMap<>();
            data.put("reconciliation_id", "sandbox-recon-001");
            data.put("status", "completed");
            data.put("progress", 100);
            data.put("discrepancy_count", 1);
            data.put("started_at", Instant.now().minusSeconds(600).toString());
            data.put("completed_at", Instant.now().toString());
            responseObj = data;

        } else if ("POST".equals(method) && path.endsWith("/actions/submit")) {
            Map<String, Object> data = new HashMap<>();
            data.put("action_id", "sandbox-action-001");
            data.put("status", "approved");
            data.put("approved_by", "sandbox-governance");
            data.put("executed_at", Instant.now().toString());
            responseObj = data;

        } else if ("GET".equals(method) && path.contains("/actions/")) {
            Map<String, Object> data = new HashMap<>();
            data.put("action_id", "sandbox-action-001");
            data.put("status", "approved");
            data.put("created_at", Instant.now().minusSeconds(300).toString());
            data.put("reviewed_at", Instant.now().toString());
            data.put("reviewed_by", "sandbox-governance");
            responseObj = data;

        } else {
            throw new OmnesightException.NotFoundException("Sandbox: unhandled path " + method + " " + path, "sandbox-404");
        }

        return mapper.convertValue(responseObj, responseClass);
    }
}
