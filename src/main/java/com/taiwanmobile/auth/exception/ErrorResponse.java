package com.taiwanmobile.auth.exception;

import java.time.Instant;
import java.util.List;

public class ErrorResponse {

    private final String message;
    private final List<String> details;
    private final Instant timestamp;

    public ErrorResponse(String message, List<String> details) {
        this.message = message;
        this.details = details;
        this.timestamp = Instant.now();
    }

    public String getMessage() {
        return message;
    }

    public List<String> getDetails() {
        return details;
    }

    public Instant getTimestamp() {
        return timestamp;
    }
}
