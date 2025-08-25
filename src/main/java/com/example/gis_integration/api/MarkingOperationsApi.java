package com.example.gis_integration.api;

import com.example.gis_integration.auth.AuthService;
import com.example.gis_integration.model.*;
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
public class MarkingOperationsApi {

    @Value("${gis-mt.api.base-url}")
    private String baseUrl;

    private final AuthService authService;
    private final RestTemplate restTemplate;

    public MarkingOperationsApi(AuthService authService, RestTemplate restTemplate) {
        this.authService = authService;
        this.restTemplate = restTemplate;
    }

    // 2.2.4.1 Ввод в оборот товара, произведенного на территории РФ
    public String introduceGoods(IntroduceGoods introduceGoods, String documentFormat) {
        String url = baseUrl + "/api/v1/lp/introduce-goods";
        String token = authService.getAccessToken();

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.set("Authorization", "Bearer " + token);
        headers.set("Document-Format", documentFormat);

        HttpEntity<IntroduceGoods> request = new HttpEntity<>(introduceGoods, headers);

        ResponseEntity<Map> response = restTemplate.postForEntity(url, request, Map.class);
        return (String) response.getBody().get("id");
    }

    // 2.2.4.1 Ввод в оборот через CSV файл
    public String introduceGoodsCsv(File csvFile) {
        String url = baseUrl + "/api/v1/lp/introduce-goods";
        String token = authService.getAccessToken();

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.MULTIPART_FORM_DATA);
        headers.set("Authorization", "Bearer " + token);
        headers.set("Document-Format", "CSV");

        MultiValueMap<String, Object> body = new LinkedMultiValueMap<>();
        body.add("file", new FileSystemResource(csvFile));

        HttpEntity<MultiValueMap<String, Object>> request = new HttpEntity<>(body, headers);

        ResponseEntity<Map> response = restTemplate.postForEntity(url, request, Map.class);
        return (String) response.getBody().get("id");
    }

    // 2.2.4.1 Ввод в оборот через XML файл
    public String introduceGoodsXml(File xmlFile) {
        String url = baseUrl + "/api/v1/lp/introduce-goods";
        String token = authService.getAccessToken();

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.MULTIPART_FORM_DATA);
        headers.set("Authorization", "Bearer " + token);
        headers.set("Document-Format", "XML");

        MultiValueMap<String, Object> body = new LinkedMultiValueMap<>();
        body.add("file", new FileSystemResource(xmlFile));

        HttpEntity<MultiValueMap<String, Object>> request = new HttpEntity<>(body, headers);

        ResponseEntity<Map> response = restTemplate.postForEntity(url, request, Map.class);
        return (String) response.getBody().get("id");
    }

    // 2.2.4.2 Ввод в оборот товара, полученного от физических лиц
    public String individualCommissioning(IndividualCommissioning individualCommissioning, String documentFormat) {
        String url = baseUrl + "/api/v1/lk/individual-commissioning";
        String token = authService.getAccessToken();

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.set("Authorization", "Bearer " + token);
        headers.set("Document-Format", documentFormat);

        HttpEntity<IndividualCommissioning> request = new HttpEntity<>(individualCommissioning, headers);

        ResponseEntity<Map> response = restTemplate.postForEntity(url, request, Map.class);
        return (String) response.getBody().get("id");
    }

    // 2.2.4.3 Ввод в оборот товара, производство вне ЕАЭС
    public String goodsImport(GoodsImport goodsImport, String documentFormat) {
        String url = baseUrl + "/api/v1/lp/goods-import";
        String token = authService.getAccessToken();

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.set("Authorization", "Bearer " + token);
        headers.set("Document-Format", documentFormat);

        HttpEntity<GoodsImport> request = new HttpEntity<>(goodsImport, headers);

        ResponseEntity<Map> response = restTemplate.postForEntity(url, request, Map.class);
        return (String) response.getBody().get("id");
    }

    // 2.2.4.4 Ввод в оборот. Трансграничная торговля
    public String crossBorder(CrossBorder crossBorder, String documentFormat) {
        String url = baseUrl + "/api/v1/crossborder";
        String token = authService.getAccessToken();

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.set("Authorization", "Bearer " + token);
        headers.set("Document-Format", documentFormat);

        HttpEntity<CrossBorder> request = new HttpEntity<>(crossBorder, headers);

        ResponseEntity<Map> response = restTemplate.postForEntity(url, request, Map.class);
        return (String) response.getBody().get("id");
    }

    // 2.2.4.5 Ввод в оборот. Маркировка остатков
    public String remaindersMarking(RemaindersMarking remaindersMarking, String documentFormat) {
        String url = baseUrl + "/api/v1/lp/introduce-ost";
        String token = authService.getAccessToken();

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.set("Authorization", "Bearer " + token);
        headers.set("Document-Format", documentFormat);

        HttpEntity<RemaindersMarking> request = new HttpEntity<>(remaindersMarking, headers);

        ResponseEntity<Map> response = restTemplate.postForEntity(url, request, Map.class);
        return (String) response.getBody().get("id");
    }

    // 2.2.4.6 Ввод в оборот. Контрактное производство РФ
    public String contractCommissioning(ContractCommissioning contractCommissioning, String documentFormat) {
        String url = baseUrl + "/api/v1/lk/contract-commissioning";
        String token = authService.getAccessToken();

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.set("Authorization", "Bearer " + token);
        headers.set("Document-Format", documentFormat);

        HttpEntity<ContractCommissioning> request = new HttpEntity<>(contractCommissioning, headers);

        ResponseEntity<Map> response = restTemplate.postForEntity(url, request, Map.class);
        return (String) response.getBody().get("id");
    }

    // 2.2.4.7 Автоматический ввод в оборот. СУЗ
    public Map<String, String> suzRollout(String omsId, Map<String, Object> rolloutRequest,
                                          String clientToken, String userName) {
        String url = baseUrl + "/api/v2/{extension}/rollout?omsId=" + omsId;
        String token = authService.getAccessToken();

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.set("Authorization", "Bearer " + token);
        headers.set("clientToken", clientToken);

        if (userName != null) {
            headers.set("userName", userName);
        }

        HttpEntity<Map<String, Object>> request = new HttpEntity<>(rolloutRequest, headers);

        ResponseEntity<Map> response = restTemplate.postForEntity(url, request, Map.class);
        return response.getBody();
    }

    // Возврат в оборот
    public String returnToCirculation(Map<String, Object> returnRequest, String documentFormat) {
        String url = baseUrl + "/api/v1/lp/return";
        String token = authService.getAccessToken();

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.set("Authorization", "Bearer " + token);
        headers.set("Document-Format", documentFormat);

        HttpEntity<Map<String, Object>> request = new HttpEntity<>(returnRequest, headers);

        ResponseEntity<Map> response = restTemplate.postForEntity(url, request, Map.class);
        return (String) response.getBody().get("id");
    }

    // Отгрузка
    public String shipGoods(Map<String, Object> shipmentRequest, String documentFormat) {
        String url = baseUrl + "/api/v1/lp/ship-goods";
        String token = authService.getAccessToken();

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.set("Authorization", "Bearer " + token);
        headers.set("Document-Format", documentFormat);

        HttpEntity<Map<String, Object>> request = new HttpEntity<>(shipmentRequest, headers);

        ResponseEntity<Map> response = restTemplate.postForEntity(url, request, Map.class);
        return (String) response.getBody().get("id");
    }

    // Отмена отгрузки
    public String cancelShipment(Map<String, Object> cancellationRequest, String documentFormat) {
        String url = baseUrl + "/api/v1/lp/cancel-shipment";
        String token = authService.getAccessToken();

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.set("Authorization", "Bearer " + token);
        headers.set("Document-Format", documentFormat);

        HttpEntity<Map<String, Object>> request = new HttpEntity<>(cancellationRequest, headers);

        ResponseEntity<Map> response = restTemplate.postForEntity(url, request, Map.class);
        return (String) response.getBody().get("id");
    }

    // Приемка
    public String acceptGoods(Map<String, Object> acceptanceRequest, String documentFormat) {
        String url = baseUrl + "/api/v1/lp/accept-goods";
        String token = authService.getAccessToken();

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.set("Authorization", "Bearer " + token);
        headers.set("Document-Format", documentFormat);

        HttpEntity<Map<String, Object>> request = new HttpEntity<>(acceptanceRequest, headers);

        ResponseEntity<Map> response = restTemplate.postForEntity(url, request, Map.class);
        return (String) response.getBody().get("id");
    }

    // Вывод товара из оборота
    public String withdrawGoods(Map<String, Object> withdrawalRequest, String documentFormat) {
        String url = baseUrl + "/api/v1/lk/receipt";
        String token = authService.getAccessToken();

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.set("Authorization", "Bearer " + token);
        headers.set("Document-Format", documentFormat);

        HttpEntity<Map<String, Object>> request = new HttpEntity<>(withdrawalRequest, headers);

        ResponseEntity<Map> response = restTemplate.postForEntity(url, request, Map.class);
        return (String) response.getBody().get("id");
    }

    // Списание ненанесенных КМ
    public String cancelKm(Map<String, Object> cancellationRequest, String documentFormat) {
        String url = baseUrl + "/api/v1/lk/km-cancellation";
        String token = authService.getAccessToken();

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.set("Authorization", "Bearer " + token);
        headers.set("Document-Format", documentFormat);

        HttpEntity<Map<String, Object>> request = new HttpEntity<>(cancellationRequest, headers);

        ResponseEntity<Map> response = restTemplate.postForEntity(url, request, Map.class);
        return (String) response.getBody().get("id");
    }

    // Списание нанесенных КИ
    public String cancelAppliedKi(Map<String, Object> cancellationRequest, String documentFormat) {
        String url = baseUrl + "/api/v1/lk/applied-km-cancellation";
        String token = authService.getAccessToken();

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.set("Authorization", "Bearer " + token);
        headers.set("Document-Format", documentFormat);

        HttpEntity<Map<String, Object>> request = new HttpEntity<>(cancellationRequest, headers);

        ResponseEntity<Map> response = restTemplate.postForEntity(url, request, Map.class);
        return (String) response.getBody().get("id");
    }

    // Перемаркировка
    public String remarkGoods(Map<String, Object> remarkRequest, String documentFormat) {
        String url = baseUrl + "/api/v1/lk/remark";
        String token = authService.getAccessToken();

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.set("Authorization", "Bearer " + token);
        headers.set("Document-Format", documentFormat);

        HttpEntity<Map<String, Object>> request = new HttpEntity<>(remarkRequest, headers);

        ResponseEntity<Map> response = restTemplate.postForEntity(url, request, Map.class);
        return (String) response.getBody().get("id");
    }

    // Получение статуса документа
    public Map<String, Object> getDocumentStatus(String docId, String docType) {
        String url = baseUrl + "/api/v1/documents/" + docId + "/status";
        String token = authService.getAccessToken();

        HttpHeaders headers = new HttpHeaders();
        headers.set("Authorization", "Bearer " + token);
        headers.set("Document-Type", docType);

        HttpEntity<String> request = new HttpEntity<>(headers);

        ResponseEntity<Map> response = restTemplate.exchange(url, HttpMethod.GET, request, Map.class);
        return response.getBody();
    }
}