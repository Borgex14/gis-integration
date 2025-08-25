package com.example.gis_integration.api;

import com.example.gis_integration.auth.AuthService;
import com.example.gis_integration.model.ProductInfo;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.test.context.TestPropertySource;
import org.springframework.web.client.RestTemplate;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

@SpringBootTest
@TestPropertySource(properties = {
        "gis.mt.base-url=https://test.example.com"
})
class IdentifyToolsApiIntegrationTest {

    @MockBean
    private RestTemplate restTemplate;

    @MockBean
    private AuthService authService;

    @Autowired
    private IdentifyToolsApi identifyToolsApi;

    @Test
    void getProductInfoByCis_shouldReturnProductInfo() {
        // Arrange
        String cis = "010463003407002921wskg1E44R1qym2406401";
        ProductInfo mockProduct = new ProductInfo();
        mockProduct.setCis(cis);

        when(authService.getAuthToken()).thenReturn("mock-token");
        when(restTemplate.exchange(
                anyString(),
                eq(HttpMethod.GET),
                any(),
                eq(ProductInfo.class),
                eq(cis))
        ).thenReturn(new ResponseEntity<>(mockProduct, HttpStatus.OK));

        // Act
        ProductInfo result = identifyToolsApi.getProductInfoByCis(cis);

        // Assert
        assertNotNull(result);
        assertEquals(cis, result.getCis());
    }
}