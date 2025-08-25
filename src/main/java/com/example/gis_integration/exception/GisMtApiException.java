package com.example.gis_integration.exception;

import org.springframework.http.HttpStatus;
import java.util.Map;
import java.util.HashMap;

public class GisMtApiException extends RuntimeException {
    private final HttpStatus statusCode;
    private final String errorMessage;
    private final String responseBody;

    public GisMtApiException(HttpStatus statusCode, String errorMessage, String responseBody) {
        super(String.format("GIS MT API Error: %s - %s", statusCode, errorMessage));
        this.statusCode = statusCode;
        this.errorMessage = errorMessage;
        this.responseBody = responseBody;
    }

    public GisMtApiException(HttpStatus statusCode, String errorMessage, String responseBody, Throwable cause) {
        super(String.format("GIS MT API Error: %s - %s", statusCode, errorMessage), cause);
        this.statusCode = statusCode;
        this.errorMessage = errorMessage;
        this.responseBody = responseBody;
    }

    public HttpStatus getStatusCode() {
        return statusCode;
    }

    public String getErrorMessage() {
        return errorMessage;
    }

    public String getResponseBody() {
        return responseBody;
    }

    public Map<String, Object> getDetails() {
        Map<String, Object> details = new HashMap<>();
        details.put("statusCode", statusCode.value());
        details.put("errorMessage", errorMessage);
        details.put("responseBody", responseBody);
        return details;
    }
}