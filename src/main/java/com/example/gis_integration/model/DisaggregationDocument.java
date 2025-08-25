package com.example.gis_integration.model;

import lombok.Data;

@Data
public class DisaggregationDocument {
    private String sourceDocumentId;
    private String reason;

    private String documentFormat = "MANUAL";
    private String productGroup = "GENERAL";
    private String type = "DISAGGREGATION";
    private String signature;
}