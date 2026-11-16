package com.omnesight.resources;

import com.omnesight.Omnesight;
import com.omnesight.models.Models.*;

public class ActionsResource {
    private final Omnesight client;

    public ActionsResource(Omnesight client) {
        this.client = client;
    }

    public ActionResult submit(ActionRequest request) {
        return client.request("POST", "/api/v1/actions/submit", request, ActionResult.class);
    }

    public ActionStatus getStatus(String actionId) {
        return client.request("GET", "/api/v1/actions/" + actionId, null, ActionStatus.class);
    }
}
