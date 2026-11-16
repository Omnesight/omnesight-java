package com.omnesight.resources;

import com.fasterxml.jackson.core.type.TypeReference;
import com.omnesight.Omnesight;
import com.omnesight.models.Models.*;

import java.util.List;

public class HackmalimResource {
    private final Omnesight client;

    public HackmalimResource(Omnesight client) {
        this.client = client;
    }

    public EngineResult runEngine(EngineRequest request) {
        return client.request("POST", "/api/v1/engines/run", request, EngineResult.class);
    }

    public List<EngineListItem> listEngines() {
        return client.requestList("GET", "/api/v1/engines", null, new TypeReference<List<EngineListItem>>() {});
    }

    public EngineListItem getEngine(String engineId) {
        return client.request("GET", "/api/v1/engines/" + engineId, null, EngineListItem.class);
    }
}
