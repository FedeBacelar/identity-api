package com.fede.identity.api.exception;

public class ErrorResponse {

    private final String code;
    private final String message;
    private final String timestamp;

    public ErrorResponse(String code, String message, String timestamp) {
        this.code = code;
        this.message = message;
        this.timestamp = timestamp;
    }

    public String getCode() {
        return this.code;
    }

    public String getMessage() {
        return this.message;
    }

    public String getTimestamp() {
        return this.timestamp;
    }

}
