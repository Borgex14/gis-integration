package com.example.gis_integration.exception;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class ApiErrorResponse {
    private String error;

    @JsonProperty("error_description")
    private String errorDescription;

    private String message;
    private String code;
    private String details;

    @JsonProperty("timestamp")
    private String timestamp;
}