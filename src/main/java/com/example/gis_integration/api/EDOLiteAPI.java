package com.example.gis_integration.api;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Map;

@Component
public class EDOLiteAPI {

        private final String baseUrl;
        private String token;
        private final HttpHeaders headers;
        private final RestTemplate restTemplate;

        public EDOLiteAPI(@Value("${gis-mt.api.base-url}") String baseUrl,
                          RestTemplate restTemplate) {
                this.baseUrl = baseUrl;
                this.restTemplate = restTemplate;
                this.headers = new HttpHeaders();
                this.headers.setContentType(MediaType.APPLICATION_JSON);
        }

        public void setToken(String token) {
                this.token = token;
                this.headers.set("Authorization", "Bearer " + token);
        }

        public String getToken() {
                return this.token;
        }

        /**
         * Конвертация даты в формат timestamp
         * @param dateStr строка с датой в формате "dd.MM.yyyy"
         * @return timestamp в секундах
         */
        public Long convertDateToTimestamp(String dateStr) {
                return convertDateToTimestamp(dateStr, "dd.MM.yyyy");
        }

        /**
         * Конвертация даты в формат timestamp
         * @param dateStr строка с датой
         * @param dateFormat формат даты (например, "dd.MM.yyyy")
         * @return timestamp в секундах
         */
        public Long convertDateToTimestamp(String dateStr, String dateFormat) {
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern(dateFormat);
                LocalDateTime dateTime = LocalDateTime.parse(dateStr, formatter);
                return dateTime.atZone(ZoneId.systemDefault()).toEpochSecond();
        }

        /**
         * 2.2.3.1 Загрузка УПД в формате XML
         */
        public String uploadUniversalTransferDocument(String xmlContent, String signature) {
                String url = baseUrl + "/api/v1/outgoing-documents";

                HttpHeaders multipartHeaders = new HttpHeaders();
                multipartHeaders.setContentType(MediaType.MULTIPART_FORM_DATA);
                multipartHeaders.set("Authorization", "Bearer " + token);

                // Здесь должна быть реализация загрузки файла
                // Для простоты примера возвращаем заглушку
                return "document-id-placeholder";
        }

        /**
         * 2.2.3.2 Загрузка черновика УПД/УПДи в формате JSON
         */
        public String createUpdDraft(Map<String, Object> documentData) {
                String url = baseUrl + "/api/v1/outgoing-documents";

                HttpEntity<Map<String, Object>> request = new HttpEntity<>(documentData, headers);

                ResponseEntity<Map> response = restTemplate.postForEntity(url, request, Map.class);
                return (String) response.getBody().get("id");
        }

        /**
         * 2.2.3.3 Получение содержимого XML документа
         */
        public String getDocumentContent(String docId, boolean isOutgoing) {
                String endpoint = isOutgoing ? "outgoing-documents" : "incoming-documents";
                String url = baseUrl + "/api/v1/" + endpoint + "/" + docId + "/content";

                HttpEntity<String> request = new HttpEntity<>(headers);
                ResponseEntity<String> response = restTemplate.exchange(url, HttpMethod.GET, request, String.class);

                return response.getBody();
        }

        /**
         * 2.2.3.4 Получение содержимого JSON документа
         */
        public Map<String, Object> getDocumentJson(String docId, boolean isOutgoing) {
                String endpoint = isOutgoing ? "outgoing-documents" : "incoming-documents";
                String url = baseUrl + "/api/v1/" + endpoint + "/" + docId;

                HttpEntity<String> request = new HttpEntity<>(headers);
                ResponseEntity<Map> response = restTemplate.exchange(url, HttpMethod.GET, request, Map.class);

                return response.getBody();
        }

        /**
         * 2.2.3.5 Подписание исходящего документа
         */
        public void signDocument(String docId, String signatureBase64) {
                String url = baseUrl + "/api/v1/outgoing-documents/" + docId + "/signature";

                HttpHeaders signatureHeaders = new HttpHeaders();
                signatureHeaders.set("Authorization", "Bearer " + token);
                signatureHeaders.set("Content-encoding", "base64");
                signatureHeaders.setContentType(MediaType.TEXT_PLAIN);

                HttpEntity<String> request = new HttpEntity<>(signatureBase64, signatureHeaders);
                restTemplate.postForEntity(url, request, Void.class);
        }

        /**
         * 2.2.3.9 Получение списка документов
         */
        public Map<String, Object> getDocumentsList(boolean isOutgoing, Map<String, String> params) {
                String endpoint = isOutgoing ? "outgoing-documents" : "incoming-documents";
                String url = baseUrl + "/api/v1/" + endpoint;

                // Добавляем параметры запроса
                if (params != null && !params.isEmpty()) {
                        url += "?";
                        for (Map.Entry<String, String> entry : params.entrySet()) {
                                url += entry.getKey() + "=" + entry.getValue() + "&";
                        }
                        url = url.substring(0, url.length() - 1); // Убираем последний &
                }

                HttpEntity<String> request = new HttpEntity<>(headers);
                ResponseEntity<Map> response = restTemplate.exchange(url, HttpMethod.GET, request, Map.class);

                return response.getBody();
        }
}