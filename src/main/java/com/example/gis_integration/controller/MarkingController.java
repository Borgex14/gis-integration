package com.example.gis_integration.controller;

import com.example.gis_integration.service.mark.MarkingService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/marking")
public class MarkingController {

    private final MarkingService markingService;

    public MarkingController(MarkingService markingService) {
        this.markingService = markingService;
    }

    @PostMapping("/introduce/russian-goods")
    public ResponseEntity<Map<String, String>> introduceRussianGoods(
            @RequestParam String participantInn,
            @RequestParam String producerInn,
            @RequestParam String ownerInn,
            @RequestParam String productionDate,
            @RequestParam String productionType,
            @RequestBody Map<String, Object> productData) {

        String docId = markingService.introduceRussianGoods(
                participantInn, producerInn, ownerInn,
                productionDate, productionType, productData
        );

        return ResponseEntity.ok(Map.of("docId", docId, "status", "CREATED"));
    }

    @PostMapping("/import/goods")
    public ResponseEntity<Map<String, String>> importGoods(
            @RequestParam String participantInn,
            @RequestParam String declarationNumber,
            @RequestParam String customsCode,
            @RequestParam Integer decisionCode,
            @RequestBody Map<String, Object> productData) {

        String docId = markingService.importGoods(
                participantInn, declarationNumber, customsCode, decisionCode, productData
        );

        return ResponseEntity.ok(Map.of("docId", docId, "status", "CREATED"));
    }

    @PostMapping("/crossborder")
    public ResponseEntity<Map<String, String>> crossBorderTrade(
            @RequestParam String participantInn,
            @RequestParam String countryOksm,
            @RequestParam String exporterName,
            @RequestParam String importDate,
            @RequestBody Map<String, Object> productData) {

        String docId = markingService.crossBorderTrade(
                participantInn, countryOksm, exporterName, importDate, productData
        );

        return ResponseEntity.ok(Map.of("docId", docId, "status", "CREATED"));
    }

    @PostMapping("/ship")
    public ResponseEntity<Map<String, String>> shipGoods(
            @RequestParam String senderInn,
            @RequestParam String receiverInn,
            @RequestParam String transferDate,
            @RequestParam String documentNumber,
            @RequestBody Map<String, Object> shipmentData) {

        String docId = markingService.shipGoodsToPartner(
                senderInn, receiverInn, transferDate, documentNumber, shipmentData
        );

        return ResponseEntity.ok(Map.of("docId", docId, "status", "CREATED"));
    }

    @PostMapping("/withdraw")
    public ResponseEntity<Map<String, String>> withdrawGoods(
            @RequestParam String participantInn,
            @RequestParam String action,
            @RequestParam String actionDate,
            @RequestParam String documentNumber,
            @RequestBody Map<String, Object> withdrawalData) {

        String docId = markingService.withdrawGoodsFromCirculation(
                participantInn, action, actionDate, documentNumber, withdrawalData
        );

        return ResponseEntity.ok(Map.of("docId", docId, "status", "CREATED"));
    }

    @GetMapping("/status/{docId}")
    public ResponseEntity<Map<String, Object>> getDocumentStatus(
            @PathVariable String docId,
            @RequestParam String docType) {

        Map<String, Object> status = markingService.getDocumentStatus(docId, docType);
        return ResponseEntity.ok(status);
    }
}