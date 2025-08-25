package com.example.gis_integration.api;

import com.example.gis_integration.auth.AuthService;
import com.example.gis_integration.model.Document;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.FileSystemResource;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestTemplate;

import java.io.File;
import java.util.Map;

@Service
public class DocumentsApi {

    @Value("${gis-mt.api.base-url}")
    private String baseUrl;

    private final AuthService authService;
    private final RestTemplate restTemplate;

    public DocumentsApi(AuthService authService, RestTemplate restTemplate) {
        this.authService = authService;
        this.restTemplate = restTemplate;
    }

    // 2.2.3.1 Загрузка УПД в формате XML
    public String uploadUpdXml(File xmlFile, String signature) {
        String url = baseUrl + "/api/v1/outgoing-documents";
        String token = authService.getAccessToken();

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.MULTIPART_FORM_DATA);
        headers.set("Authorization", "Bearer " + token);

        MultiValueMap<String, Object> body = new LinkedMultiValueMap<>();
        body.add("content", new FileSystemResource(xmlFile));

        if (signature != null) {
            body.add("signature", signature);
        }

        HttpEntity<MultiValueMap<String, Object>> request = new HttpEntity<>(body, headers);

        ResponseEntity<Map> response = restTemplate.postForEntity(url, request, Map.class);
        return (String) response.getBody().get("id");
    }

    // 2.2.3.2 Загрузка черновика УПД/УПДи в формате JSON
    public String createUpdDraft(Document document, Boolean requiresRecipientSignature,
                                 Integer type, String parentId) {
        String url = baseUrl + "/api/v1/outgoing-documents";
        String token = authService.getAccessToken();

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.set("Authorization", "Bearer " + token);

        Map<String, Object> requestBody = Map.of(
                "content", document.getContent(),
                "requires_recipient_signature", requiresRecipientSignature,
                "type", type,
                "parent_id", parentId
        );

        HttpEntity<Map<String, Object>> request = new HttpEntity<>(requestBody, headers);

        ResponseEntity<Map> response = restTemplate.postForEntity(url, request, Map.class);
        return (String) response.getBody().get("id");
    }

    // 2.2.3.3 Получение содержимого XML документа
    public String getDocumentContent(String docId, boolean isOutgoing) {
        String endpoint = isOutgoing ? "outgoing-documents" : "incoming-documents";
        String url = baseUrl + "/api/v1/" + endpoint + "/" + docId + "/content";
        String token = authService.getAccessToken();

        HttpHeaders headers = new HttpHeaders();
        headers.set("Authorization", "Bearer " + token);

        HttpEntity<String> request = new HttpEntity<>(headers);

        ResponseEntity<String> response = restTemplate.exchange(
                url, HttpMethod.GET, request, String.class);

        return response.getBody();
    }

    // 2.2.3.4 Получение содержимого JSON документа
    public Document getDocumentJson(String docId, boolean isOutgoing) {
        String endpoint = isOutgoing ? "outgoing-documents" : "incoming-documents";
        String url = baseUrl + "/api/v1/" + endpoint + "/" + docId;
        String token = authService.getAccessToken();

        HttpHeaders headers = new HttpHeaders();
        headers.set("Authorization", "Bearer " + token);

        HttpEntity<String> request = new HttpEntity<>(headers);

        ResponseEntity<Document> response = restTemplate.exchange(
                url, HttpMethod.GET, request, Document.class);

        return response.getBody();
    }

    // 2.2.3.5 Подписание исходящего документа
    public void signDocument(String docId, String signatureBase64) {
        String url = baseUrl + "/api/v1/outgoing-documents/" + docId + "/signature";
        String token = authService.getAccessToken();

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.TEXT_PLAIN);
        headers.set("Content-encoding", "base64");
        headers.set("Authorization", "Bearer " + token);

        HttpEntity<String> request = new HttpEntity<>(signatureBase64, headers);

        restTemplate.postForEntity(url, request, Void.class);
    }

    // 2.2.3.6 Редактирование черновика УПД/УПДи
    public void updateDocumentDraft(String docId, Document document) {
        String url = baseUrl + "/api/v1/outgoing-documents/" + docId;
        String token = authService.getAccessToken();

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.set("Authorization", "Bearer " + token);

        HttpEntity<Document> request = new HttpEntity<>(document, headers);

        restTemplate.put(url, request);
    }

    // 2.2.3.7 Получение печатной формы
    public byte[] getPrintForm(String docId, boolean isOutgoing) {
        String endpoint = isOutgoing ? "outgoing-documents" : "incoming-documents";
        String url = baseUrl + "/api/v1/" + endpoint + "/" + docId + "/print";
        String token = authService.getAccessToken();

        HttpHeaders headers = new HttpHeaders();
        headers.set("Authorization", "Bearer " + token);

        HttpEntity<String> request = new HttpEntity<>(headers);

        ResponseEntity<byte[]> response = restTemplate.exchange(
                url, HttpMethod.GET, request, byte[].class);

        return response.getBody();
    }

    // 2.2.3.8 Получение ZIP архива
    public byte[] getDocumentZip(String docId, boolean isOutgoing) {
        String endpoint = isOutgoing ? "outgoing-documents" : "incoming-documents";
        String url = baseUrl + "/api/v1/" + endpoint + "/" + docId;
        String token = authService.getAccessToken();

        HttpHeaders headers = new HttpHeaders();
        headers.set("Authorization", "Bearer " + token);
        headers.set("Accept", "application/zip");

        HttpEntity<String> request = new HttpEntity<>(headers);

        ResponseEntity<byte[]> response = restTemplate.exchange(
                url, HttpMethod.GET, request, byte[].class);

        return response.getBody();
    }

    // 2.2.3.9 Получение списка документов
    public Map<String, Object> getDocumentsList(boolean isOutgoing, Map<String, String> params) {
        String endpoint = isOutgoing ? "outgoing-documents" : "incoming-documents";
        String url = baseUrl + "/api/v1/" + endpoint;
        String token = authService.getAccessToken();

        // Добавляем параметры запроса
        if (params != null && !params.isEmpty()) {
            url += "?";
            for (Map.Entry<String, String> entry : params.entrySet()) {
                url += entry.getKey() + "=" + entry.getValue() + "&";
            }
            url = url.substring(0, url.length() - 1); // Убираем последний &
        }

        HttpHeaders headers = new HttpHeaders();
        headers.set("Authorization", "Bearer " + token);

        HttpEntity<String> request = new HttpEntity<>(headers);

        ResponseEntity<Map> response = restTemplate.exchange(
                url, HttpMethod.GET, request, Map.class);

        return response.getBody();
    }
}