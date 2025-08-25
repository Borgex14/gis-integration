package com.example.gis_integration.model;

import lombok.Data;

@Data
public class DocumentResponse {
    private String value;
    private String status;
    private String message;
    private String documentId;

    public DocumentResponse(String value) {
        this.value = value;
    }
}