package com.example.gis_integration.exception;

import lombok.Getter;

import java.util.List;
import java.util.Map;

@Getter
public class DocumentValidationException extends RuntimeException {
    private List<String> errors;
    private Map<String, String> fieldErrors;

    public DocumentValidationException(String message) {
        super(message);
    }

    public DocumentValidationException(String message, List<String> errors) {
        super(message);
        this.errors = errors;
    }

    public DocumentValidationException(String message, Map<String, String> fieldErrors) {
        super(message);
        this.fieldErrors = fieldErrors;
    }

    public DocumentValidationException(String message, List<String> errors, Map<String, String> fieldErrors) {
        super(message);
        this.errors = errors;
        this.fieldErrors = fieldErrors;
    }

}