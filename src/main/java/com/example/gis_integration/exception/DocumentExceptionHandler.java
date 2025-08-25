package com.example.gis_integration.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;

@ControllerAdvice
public class DocumentExceptionHandler {

    @ExceptionHandler(DocumentValidationException.class)
    public ResponseEntity<ErrorResponse> handleValidationException(DocumentValidationException ex, WebRequest request) {
        ErrorResponse response;

        if (ex.getErrors() != null && !ex.getErrors().isEmpty()) {
            response = ErrorResponse.withErrors(
                    HttpStatus.BAD_REQUEST.value(),
                    ex.getMessage(),
                    ex.getErrors()
            );
        } else if (ex.getFieldErrors() != null && !ex.getFieldErrors().isEmpty()) {
            response = ErrorResponse.withFieldErrors(
                    HttpStatus.BAD_REQUEST.value(),
                    ex.getMessage(),
                    ex.getFieldErrors()
            );
        } else {
            response = ErrorResponse.withSingleError(
                    HttpStatus.BAD_REQUEST.value(),
                    ex.getMessage(),
                    ex.getMessage()
            );
        }

        return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(DocumentProcessingException.class)
    public ResponseEntity<ErrorResponse> handleProcessingException(DocumentProcessingException ex, WebRequest request) {
        ErrorResponse response = ErrorResponse.withSingleError(
                HttpStatus.INTERNAL_SERVER_ERROR.value(),
                "Document processing failed",
                ex.getMessage()
        );
        return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleGlobalException(Exception ex, WebRequest request) {
        ErrorResponse response = ErrorResponse.withSingleError(
                HttpStatus.INTERNAL_SERVER_ERROR.value(),
                "An unexpected error occurred",
                ex.getMessage()
        );
        return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
    }
}