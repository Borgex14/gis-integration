package com.example.gis_integration.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
class ImportProduct {
    @JsonProperty("uit_code")
    private String uitCode;

    @JsonProperty("uitu_code")
    private String uituCode;

    @JsonProperty("tnved_code")
    private String tnvedCode;

    @JsonProperty("certificate_document")
    private String certificateDocument;

    @JsonProperty("certificate_document_number")
    private String certificateDocumentNumber;

    @JsonProperty("certificate_document_date")
    private Long certificateDocumentDate;
}
