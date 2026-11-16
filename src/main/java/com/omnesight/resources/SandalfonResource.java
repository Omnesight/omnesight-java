package com.omnesight.resources;

import com.omnesight.Omnesight;
import com.omnesight.models.Models.*;

public class SandalfonResource {
    private final Omnesight client;

    public SandalfonResource(Omnesight client) {
        this.client = client;
    }

    public SandalfonResult query(SandalfonQuery query) {
        return client.request("POST", "/api/v1/sandalfon/query", query, SandalfonResult.class);
    }
}
