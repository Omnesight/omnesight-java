package com.omnesight;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.omnesight.errors.OmnesightException;
import com.omnesight.resources.*;
import com.omnesight.sandbox.SandboxEngine;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;

public class Omnesight {
    public static final String VERSION = "1.2.0";
    public static final String DEFAULT_BASE_URL = "https://mlops-api.omnesight.com";
    public static final String SANDBOX_BASE_URL = "https://sandbox.omnesight.com";
    public static final String USER_AGENT = "omnesight-java-sdk/" + VERSION;

    private final String apiKey;
    private final String baseURL;
    private final boolean sandbox;
    private final HttpClient httpClient;
    private final ObjectMapper mapper;
    private final SandboxEngine sandboxEngine;

    // Public API Resources
    public final HackmalimResource hackmalim;
    public final SandalfonResource sandalfon;
    public final TelemetryResource telemetry;
    public final ReconciliationResource reconciliation;
    public final ActionsResource actions;

    private Omnesight(Builder builder) {
        this.apiKey = builder.apiKey;
        this.sandbox = builder.sandbox;
        this.baseURL = builder.sandbox ? SANDBOX_BASE_URL : builder.baseURL;
        this.httpClient = builder.httpClient != null ? builder.httpClient : HttpClient.newBuilder()
                .connectTimeout(Duration.ofSeconds(15))
                .build();
        this.mapper = new ObjectMapper();
        this.sandboxEngine = builder.sandbox ? new SandboxEngine() : null;

        this.hackmalim = new HackmalimResource(this);
        this.sandalfon = new SandalfonResource(this);
        this.telemetry = new TelemetryResource(this);
        this.reconciliation = new ReconciliationResource(this);
        this.actions = new ActionsResource(this);
    }

    public static Builder builder() {
        return new Builder();
    }

    public static Omnesight create(String apiKey) {
        return builder().apiKey(apiKey).build();
    }

    public static Omnesight createSandbox() {
        return builder().apiKey("sandbox").sandbox(true).build();
    }

    public boolean isSandbox() {
        return sandbox;
    }

    public <T> T request(String method, String path, Object body, Class<T> responseClass) {
        if (sandbox) {
            return sandboxEngine.handle(method, path, body, responseClass);
        }
        return executeHttp(method, path, body, responseClass, null);
    }

    public <T> T requestList(String method, String path, Object body, TypeReference<T> typeRef) {
        if (sandbox) {
            Object raw = sandboxEngine.handle(method, path, body, Object.class);
            return mapper.convertValue(raw, typeRef);
        }
        return executeHttp(method, path, body, null, typeRef);
    }

    private <T> T executeHttp(String method, String path, Object body, Class<T> responseClass, TypeReference<T> typeRef) {
        try {
            String url = baseURL + path;
            HttpRequest.Builder reqBuilder = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .header("Authorization", "Bearer " + apiKey)
                    .header("User-Agent", USER_AGENT)
                    .header("Content-Type", "application/json")
                    .header("Accept", "application/json");

            if ("POST".equalsIgnoreCase(method)) {
                String jsonBody = body != null ? mapper.writeValueAsString(body) : "{}";
                reqBuilder.POST(HttpRequest.BodyPublishers.ofString(jsonBody));
            } else {
                reqBuilder.GET();
            }

            HttpResponse<String> response = httpClient.send(reqBuilder.build(), HttpResponse.BodyHandlers.ofString());
            int code = response.statusCode();

            if (code >= 200 && code < 300) {
                if (responseClass != null) {
                    return mapper.readValue(response.body(), responseClass);
                } else if (typeRef != null) {
                    return mapper.readValue(response.body(), typeRef);
                }
                return null;
            }

            handleError(code, response.body());
            return null;
        } catch (OmnesightException e) {
            throw e;
        } catch (Exception e) {
            throw new OmnesightException("Omnesight request failed: " + e.getMessage(), e);
        }
    }

    private void handleError(int statusCode, String responseBody) {
        String msg = "HTTP " + statusCode + ": " + responseBody;
        switch (statusCode) {
            case 401 -> throw new OmnesightException.AuthenticationException(msg, null);
            case 403 -> throw new OmnesightException.PolicyViolationException(msg, null);
            case 404 -> throw new OmnesightException.NotFoundException(msg, null);
            case 429 -> throw new OmnesightException.RateLimitException(msg, null);
            default -> throw new OmnesightException.ServerException(msg, statusCode, null);
        }
    }

    public static class Builder {
        private String apiKey;
        private String baseURL = DEFAULT_BASE_URL;
        private boolean sandbox = false;
        private HttpClient httpClient;

        public Builder apiKey(String apiKey) {
            this.apiKey = apiKey;
            return this;
        }

        public Builder baseURL(String baseURL) {
            this.baseURL = baseURL;
            return this;
        }

        public Builder sandbox(boolean sandbox) {
            this.sandbox = sandbox;
            return this;
        }

        public Builder httpClient(HttpClient httpClient) {
            this.httpClient = httpClient;
            return this;
        }

        public Omnesight build() {
            if (apiKey == null || apiKey.isBlank()) {
                throw new IllegalArgumentException("Omnesight API key must not be null or blank");
            }
            return new Omnesight(this);
        }
    }
}
