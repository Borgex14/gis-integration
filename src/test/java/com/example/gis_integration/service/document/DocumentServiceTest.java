package com.example.gis_integration.service.document;

import com.example.gis_integration.api.EDOLiteAPI;
import com.example.gis_integration.auth.AuthService;
import com.example.gis_integration.model.DocumentResponse;
import com.example.gis_integration.model.OstDescriptionDocument;
import com.example.gis_integration.model.ProductDescription;
import com.example.gis_integration.service.CryptoProService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.Import;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestTemplate;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.when;

@SpringBootTest
@Import({DocumentService.class})
class DocumentServiceTest {

    @MockBean
    private RestTemplate restTemplate;

    @MockBean
    private CryptoProService cryptoProService;

    @MockBean
    private EDOLiteAPI edoLiteAPI;

    @MockBean
    private AuthService authService;

    @Autowired
    private DocumentService documentService;

    @Test
    void createOstDescription_shouldReturnDocumentId() {
        OstDescriptionDocument doc = new OstDescriptionDocument();
        doc.setParticipantInn("1234567890");
        doc.setProducts(List.of(new ProductDescription()));

        when(authService.getAuthToken()).thenReturn("test-token");
        when(cryptoProService.isEnabled()).thenReturn(true);
        when(cryptoProService.signDocument(any())).thenReturn("signature");
        when(restTemplate.exchange(
                anyString(),
                eq(HttpMethod.POST),
                any(),
                eq(DocumentResponse.class),
                anyString())
        ).thenReturn(new ResponseEntity<>(new DocumentResponse("doc123"), HttpStatus.OK));

        String result = documentService.createOstDescription(doc);

        assertEquals("doc123", result);
    }
}