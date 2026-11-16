package com.omnesight.resources;

import com.fasterxml.jackson.core.type.TypeReference;
import com.omnesight.Omnesight;
import com.omnesight.models.Models.*;

import java.util.List;
import java.util.Map;

public class TelemetryResource {
    private final Omnesight client;

    public TelemetryResource(Omnesight client) {
        this.client = client;
    }

    public TelemetryIngestResponse ingestStream(List<TelemetryEvent> events) {
        return client.request("POST", "/api/v1/telemetry/ingest", Map.of("events", events), TelemetryIngestResponse.class);
    }

    public List<TelemetryRecord> query(TelemetryQuery query) {
        return client.requestList("POST", "/api/v1/telemetry/query", query, new TypeReference<List<TelemetryRecord>>() {});
    }
}
