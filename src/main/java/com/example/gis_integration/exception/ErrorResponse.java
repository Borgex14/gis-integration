package com.example.gis_integration.exception;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

public class ErrorResponse {
    private int status;
    private String message;
    private LocalDateTime timestamp;
    private List<String> errors;
    private Map<String, String> fieldErrors;
    private Map<String, Object> details;

    private ErrorResponse(int status, String message) {
        this.status = status;
        this.message = message;
        this.timestamp = LocalDateTime.now();
    }

    public static ErrorResponse create(int status, String message) {
        return new ErrorResponse(status, message);
    }

    public static ErrorResponse withErrors(int status, String message, List<String> errors) {
        ErrorResponse response = new ErrorResponse(status, message);
        response.errors = errors;
        return response;
    }

    public static ErrorResponse withFieldErrors(int status, String message, Map<String, String> fieldErrors) {
        ErrorResponse response = new ErrorResponse(status, message);
        response.fieldErrors = fieldErrors;
        return response;
    }

    public static ErrorResponse withSingleError(int status, String message, String error) {
        ErrorResponse response = new ErrorResponse(status, message);
        response.errors = List.of(error);
        return response;
    }

    public static ErrorResponse withDetails(int status, String message, Map<String, Object> details) {
        ErrorResponse response = new ErrorResponse(status, message);
        response.details = details;
        return response;
    }

    public int getStatus() {
        return status;
    }

    public String getMessage() {
        return message;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public List<String> getErrors() {
        return errors;
    }

    public Map<String, String> getFieldErrors() {
        return fieldErrors;
    }

    public Map<String, Object> getDetails() {
        return details;
    }
}