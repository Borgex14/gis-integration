package com.example.gis_integration.service.document;

import com.example.gis_integration.api.EDOLiteAPI;
import com.example.gis_integration.auth.AuthService;
import com.example.gis_integration.model.*;
import com.example.gis_integration.service.CryptoProService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;

import java.util.Map;

@Service
public class DocumentService {

    private final EDOLiteAPI edoLiteAPI;
    private final RestTemplate restTemplate;
    private final AuthService authService;
    private final CryptoProService cryptoProService;

    @Value("${gis.mt.base-url}")
    private String baseUrl;

    public DocumentService(EDOLiteAPI edoLiteAPI, RestTemplate restTemplate,
                           AuthService authService, @Autowired(required = false) CryptoProService cryptoProService) {
        this.edoLiteAPI = edoLiteAPI;
        this.restTemplate = restTemplate;
        this.authService = authService;
        this.cryptoProService = cryptoProService;
    }

    public String createUniversalTransferDocument(Map<String, Object> documentData) {
        Map<String, Object> preparedData = prepareDocumentData(documentData);
        String docId = edoLiteAPI.createUpdDraft(preparedData);
        return docId;
    }

    public String signAndSendDocument(String docId, String signature) {
        edoLiteAPI.signDocument(docId, signature);
        return docId;
    }

    public Map<String, Object> getDocumentInfo(String docId, boolean isOutgoing) {
        return edoLiteAPI.getDocumentJson(docId, isOutgoing);
    }

    public String createOstDescription(OstDescriptionDocument document) {
        return createDocument(document, "OST_DESCRIPTION");
    }

    public String createAggregation(AggregationDocument document) {
        return createDocument(document, "AGGREGATION_DOCUMENT");
    }

    public String createReaggregation(ReaggregationDocument document) {
        return createDocument(document, "REAGGREGATION_DOCUMENT");
    }

    public String createDisaggregation(DisaggregationDocument document) {
        return createDocument(document, "DISAGGREGATION_DOCUMENT");
    }

    private String createDocument(Object documentRequest, String docType) {
        HttpHeaders headers = createHeaders();

        if (documentRequest instanceof DocumentRequest) {
            ((DocumentRequest) documentRequest).setType(docType);
        }

        String signature = (cryptoProService != null && cryptoProService.isEnabled()) ?
                cryptoProService.signDocument(documentRequest) :
                "MOCK_SIGNATURE_FOR_DEV";

        if (documentRequest instanceof DocumentRequest) {
            ((DocumentRequest) documentRequest).setSignature(signature);
        }

        ResponseEntity<DocumentResponse> response = restTemplate.exchange(
                baseUrl + "/lk/documents/create?pg={productGroup}",
                HttpMethod.POST,
                new HttpEntity<>(documentRequest, headers),
                DocumentResponse.class,
                getProductGroup(documentRequest));

        return response.getBody().getValue();
    }

    private HttpHeaders createHeaders() {
        HttpHeaders headers = new HttpHeaders();
        headers.set("Authorization", "Bearer " + authService.getAuthToken());
        headers.setContentType(MediaType.APPLICATION_JSON);
        return headers;
    }

    private String getProductGroup(Object document) {
        if (document instanceof DocumentRequest) {
            return ((DocumentRequest) document).getProductGroup();
        }
        return "default";
    }

    private Map<String, Object> prepareDocumentData(Map<String, Object> rawData) {
        if (rawData.containsKey("date")) {
            String dateStr = (String) rawData.get("date");
            Long timestamp = edoLiteAPI.convertDateToTimestamp(dateStr);
            rawData.put("date", timestamp);
        }
        return rawData;
    }
}