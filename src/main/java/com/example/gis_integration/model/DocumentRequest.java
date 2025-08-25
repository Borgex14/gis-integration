package com.example.gis_integration.model;

import lombok.Data;

@Data
public class DocumentRequest {
    private String documentFormat;
    private String productGroup;
    private String type;
    private String signature;
    private Object documentData;

    public static DocumentRequest forOstDescription(OstDescriptionDocument document) {
        DocumentRequest request = new DocumentRequest();
        request.setDocumentFormat("MANUAL");
        request.setProductGroup("clothes");
        request.setType("OST_DESCRIPTION");
        request.setDocumentData(document);
        return request;
    }

    public static DocumentRequest forAggregation(AggregationDocument document) {
        DocumentRequest request = new DocumentRequest();
        request.setDocumentFormat("MANUAL");
        request.setProductGroup("shoes");
        request.setType("AGGREGATION");
        request.setDocumentData(document);
        return request;
    }

    public static DocumentRequest forReaggregation(ReaggregationDocument document) {
        DocumentRequest request = new DocumentRequest();
        request.setDocumentFormat("MANUAL");
        request.setProductGroup("GENERAL");
        request.setType("REAGGREGATION");
        request.setDocumentData(document);
        return request;
    }

    public static DocumentRequest forDisaggregation(DisaggregationDocument document) {
        DocumentRequest request = new DocumentRequest();
        request.setDocumentFormat("MANUAL");
        request.setProductGroup("GENERAL");
        request.setType("DISAGGREGATION");
        request.setDocumentData(document);
        return request;
    }
}