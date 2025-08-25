package com.example.gis_integration.controller;

import com.example.gis_integration.model.AggregationDocument;
import com.example.gis_integration.model.DisaggregationDocument;
import com.example.gis_integration.model.OstDescriptionDocument;
import com.example.gis_integration.model.ReaggregationDocument;
import com.example.gis_integration.service.document.DocumentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/documents")
@RequiredArgsConstructor
public class DocumentController {
    private final DocumentService documentService;

    @PostMapping("/ost-description")
    public ResponseEntity<String> createOstDescription(@RequestBody OstDescriptionDocument document) {
        String docId = documentService.createOstDescription(document);
        return ResponseEntity.ok(docId);
    }

    @PostMapping("/aggregation")
    public ResponseEntity<String> createAggregation(@RequestBody AggregationDocument document) {
        String docId = documentService.createAggregation(document);
        return ResponseEntity.ok(docId);
    }

    @PostMapping("/reaggregation")
    public ResponseEntity<String> createReaggregation(@RequestBody ReaggregationDocument document) {
        String docId = documentService.createReaggregation(document);
        return ResponseEntity.ok(docId);
    }

    @PostMapping("/disaggregation")
    public ResponseEntity<String> createDisaggregation(@RequestBody DisaggregationDocument document) {
        String docId = documentService.createDisaggregation(document);
        return ResponseEntity.ok(docId);
    }
}
