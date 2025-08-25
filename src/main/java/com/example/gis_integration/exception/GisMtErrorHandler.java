package com.example.gis_integration.exception;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.client.ClientHttpResponse;
import org.springframework.lang.NonNull;
import org.springframework.web.client.DefaultResponseErrorHandler;

import java.io.IOException;
import java.nio.charset.StandardCharsets;

public class GisMtErrorHandler extends DefaultResponseErrorHandler {

    private final ObjectMapper objectMapper = new ObjectMapper();

    @Override
    public boolean hasError(@NonNull ClientHttpResponse response) throws IOException {
        return super.hasError(response);
    }

    @Override
    public void handleError(@NonNull ClientHttpResponse response) throws IOException {
        HttpStatus statusCode = (HttpStatus) response.getStatusCode();
        String responseBody = new String(response.getBody().readAllBytes(), StandardCharsets.UTF_8);

        try {
            if (statusCode == HttpStatus.UNAUTHORIZED) {
                throw new GisMtApiException(statusCode, "Authentication failed", responseBody);
            }

            if (statusCode == HttpStatus.FORBIDDEN) {
                throw new GisMtApiException(statusCode, "Access denied", responseBody);
            }

            String errorMessage = parseErrorMessage(responseBody, response.getHeaders().getContentType());

            throw new GisMtApiException(statusCode, errorMessage, responseBody);

        } catch (GisMtApiException e) {
            throw e;
        } catch (Exception e) {
            throw new GisMtApiException(statusCode,
                    "Unknown API error: " + e.getMessage(),
                    responseBody,
                    e);
        }
    }

    private String parseErrorMessage(String body, MediaType contentType) {
        try {
            if (contentType != null && contentType.includes(MediaType.APPLICATION_JSON)) {
                ApiErrorResponse errorResponse = objectMapper.readValue(body, ApiErrorResponse.class);

                if (errorResponse.getMessage() != null) {
                    return errorResponse.getMessage();
                }
                if (errorResponse.getError() != null) {
                    return errorResponse.getError() +
                            (errorResponse.getErrorDescription() != null ?
                                    ": " + errorResponse.getErrorDescription() : "");
                }
            }

            return extractErrorMessageFromBody(body);

        } catch (Exception e) {
            return "Failed to parse error response: " + e.getMessage();
        }
    }

    private String extractErrorMessageFromBody(String body) {
        if (body == null || body.trim().isEmpty()) {
            return "Empty error response";
        }

        if (body.length() < 500) {
            return body;
        }

        return body.substring(0, Math.min(200, body.length())) + "...";
    }
}