package com.omnesight.errors;

public class OmnesightException extends RuntimeException {
    private final int statusCode;
    private final String requestId;

    public OmnesightException(String message, int statusCode, String requestId) {
        super(message);
        this.statusCode = statusCode;
        this.requestId = requestId;
    }

    public OmnesightException(String message, Throwable cause) {
        super(message, cause);
        this.statusCode = 0;
        this.requestId = null;
    }

    public int getStatusCode() {
        return statusCode;
    }

    public String getRequestId() {
        return requestId;
    }

    public static class AuthenticationException extends OmnesightException {
        public AuthenticationException(String message, String requestId) {
            super(message, 401, requestId);
        }
    }

    public static class PolicyViolationException extends OmnesightException {
        public PolicyViolationException(String message, String requestId) {
            super(message, 403, requestId);
        }
    }

    public static class NotFoundException extends OmnesightException {
        public NotFoundException(String message, String requestId) {
            super(message, 404, requestId);
        }
    }

    public static class RateLimitException extends OmnesightException {
        public RateLimitException(String message, String requestId) {
            super(message, 429, requestId);
        }
    }

    public static class ServerException extends OmnesightException {
        public ServerException(String message, int code, String requestId) {
            super(message, code, requestId);
        }
    }
}
