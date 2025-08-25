package com.example.gis_integration.factory;

import com.example.gis_integration.model.*;
import org.springframework.stereotype.Service;

@Service
public class DocumentFactory {

    public DocumentRequest createOstRequest(OstDescriptionDocument document) {
        return DocumentRequest.forOstDescription(document);
    }

    public DocumentRequest createAggregationRequest(AggregationDocument document) {
        return DocumentRequest.forAggregation(document);
    }

    public DocumentRequest createReaggregationRequest(ReaggregationDocument document) {
        return DocumentRequest.forReaggregation(document);
    }

    public DocumentRequest createDisaggregationRequest(DisaggregationDocument document) {
        return DocumentRequest.forDisaggregation(document);
    }

    public DocumentRequest createRequest(Object document, String documentFormat,
                                         String productGroup, String type) {
        DocumentRequest request = new DocumentRequest();
        request.setDocumentFormat(documentFormat);
        request.setProductGroup(productGroup);
        request.setType(type);
        request.setDocumentData(document);
        return request;
    }
}