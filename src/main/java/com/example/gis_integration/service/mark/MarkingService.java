package com.example.gis_integration.service.mark;

import com.example.gis_integration.api.MarkingOperationsApi;
import com.example.gis_integration.model.CrossBorder;
import com.example.gis_integration.model.GoodsImport;
import com.example.gis_integration.model.IntroduceGoods;
import com.example.gis_integration.util.ValidationUtils;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class MarkingService {

    private final MarkingOperationsApi markingOperationsApi;

    public MarkingService(MarkingOperationsApi markingOperationsApi) {
        this.markingOperationsApi = markingOperationsApi;
    }

    public String introduceRussianGoods(String participantInn, String producerInn, String ownerInn,
                                        String productionDate, String productionType,
                                        Map<String, Object> productData) {

        if (!ValidationUtils.isValidInn(participantInn) ||
                !ValidationUtils.isValidInn(producerInn) ||
                !ValidationUtils.isValidInn(ownerInn)) {
            throw new IllegalArgumentException("Invalid INN format");
        }

        if (!ValidationUtils.isValidProductionType(productionType)) {
            throw new IllegalArgumentException("Invalid production type");
        }

        IntroduceGoods introduceGoods = new IntroduceGoods();
        introduceGoods.setParticipantInn(participantInn);
        introduceGoods.setProducerInn(producerInn);
        introduceGoods.setOwnerInn(ownerInn);
        introduceGoods.setProductionDate(productionDate);
        introduceGoods.setProductionType(productionType);

        // Здесь должна быть логика создания списка продуктов
        // на основе productData

        return markingOperationsApi.introduceGoods(introduceGoods, "MANUAL");
    }

    public String importGoods(String participantInn, String declarationNumber,
                              String customsCode, Integer decisionCode,
                              Map<String, Object> productData) {

        if (!ValidationUtils.isValidInn(participantInn)) {
            throw new IllegalArgumentException("Invalid INN format");
        }

        GoodsImport goodsImport = new GoodsImport();
        goodsImport.setParticipantInn(participantInn);
        goodsImport.setDeclarationNumber(declarationNumber);
        goodsImport.setCustomsCode(customsCode);
        goodsImport.setDecisionCode(decisionCode);

        // Здесь должна быть логика создания списка импортных продуктов

        return markingOperationsApi.goodsImport(goodsImport, "MANUAL");
    }

    public String crossBorderTrade(String participantInn, String countryOksm,
                                   String exporterName, String importDate,
                                   Map<String, Object> productData) {

        if (!ValidationUtils.isValidInn(participantInn)) {
            throw new IllegalArgumentException("Invalid INN format");
        }

        CrossBorder crossBorder = new CrossBorder();
        crossBorder.setTradeParticipantInn(participantInn);
        crossBorder.setCountryOksm(countryOksm);
        crossBorder.setExporterName(exporterName);
        crossBorder.setImportDate(importDate);

        // Здесь должна быть логика создания списка трансграничных продуктов

        return markingOperationsApi.crossBorder(crossBorder, "MANUAL");
    }

    public String shipGoodsToPartner(String senderInn, String receiverInn,
                                     String transferDate, String documentNumber,
                                     Map<String, Object> shipmentData) {

        if (!ValidationUtils.isValidInn(senderInn) || !ValidationUtils.isValidInn(receiverInn)) {
            throw new IllegalArgumentException("Invalid INN format");
        }

        Map<String, Object> shipmentRequest = new HashMap<>();
        shipmentRequest.put("sender_inn", senderInn);
        shipmentRequest.put("receiver_inn", receiverInn);
        shipmentRequest.put("transfer_date", transferDate);
        shipmentRequest.put("document_number", documentNumber);
        shipmentRequest.putAll(shipmentData);

        return markingOperationsApi.shipGoods(shipmentRequest, "MANUAL");
    }

    public String withdrawGoodsFromCirculation(String participantInn, String action,
                                               String actionDate, String documentNumber,
                                               Map<String, Object> withdrawalData) {

        if (!ValidationUtils.isValidInn(participantInn)) {
            throw new IllegalArgumentException("Invalid INN format");
        }

        Map<String, Object> withdrawalRequest = new HashMap<>();
        withdrawalRequest.put("inn", participantInn);
        withdrawalRequest.put("action", action);
        withdrawalRequest.put("action_date", actionDate);
        withdrawalRequest.put("document_number", documentNumber);
        withdrawalRequest.putAll(withdrawalData);

        return markingOperationsApi.withdrawGoods(withdrawalRequest, "MANUAL");
    }

    public Map<String, Object> getDocumentStatus(String docId, String docType) {
        return markingOperationsApi.getDocumentStatus(docId, docType);
    }
}