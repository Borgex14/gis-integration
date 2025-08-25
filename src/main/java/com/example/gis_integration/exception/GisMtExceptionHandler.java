package com.example.gis_integration.exception;

import jakarta.security.auth.message.AuthException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GisMtExceptionHandler {

    @ExceptionHandler(GisMtApiException.class)
    public ResponseEntity<ErrorResponse> handleGisMtApiException(GisMtApiException ex) {
        ErrorResponse response = ErrorResponse.withDetails(
                ex.getStatusCode().value(),
                ex.getMessage(),
                ex.getDetails()
        );
        return new ResponseEntity<>(response, ex.getStatusCode());
    }

    @ExceptionHandler(AuthException.class)
    public ResponseEntity<ErrorResponse> handleAuthException(AuthException ex) {
        ErrorResponse response = ErrorResponse.withSingleError(
                HttpStatus.UNAUTHORIZED.value(),
                "Authentication failed",
                ex.getMessage()
        );
        return new ResponseEntity<>(response, HttpStatus.UNAUTHORIZED);
    }
}