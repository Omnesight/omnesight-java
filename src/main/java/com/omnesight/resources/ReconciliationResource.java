package com.omnesight.resources;

import com.omnesight.Omnesight;
import com.omnesight.models.Models.*;

import java.util.List;

public class ReconciliationResource {
    private final Omnesight client;

    public ReconciliationResource(Omnesight client) {
        this.client = client;
    }

    public List<Discrepancy> scanDiscrepancies(ReconciliationRequest request) {
        ReconciliationResponse response = client.request("POST", "/api/v1/reconciliation/scan", request, ReconciliationResponse.class);
        return response != null ? response.discrepancies() : List.of();
    }

    public ReconciliationStatus getStatus(String reconciliationId) {
        return client.request("GET", "/api/v1/reconciliation/" + reconciliationId, null, ReconciliationStatus.class);
    }
}
