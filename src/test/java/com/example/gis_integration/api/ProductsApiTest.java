package com.example.gis_integration.api;

import com.example.gis_integration.auth.AuthService;
import com.example.gis_integration.model.ProductFilter;
import com.example.gis_integration.model.ProductInfo;
import com.example.gis_integration.model.ProductListResponse;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestTemplate;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProductsApiTest {

    @Mock
    private RestTemplate restTemplate;

    @Mock
    private AuthService authService;

    @InjectMocks
    private ProductsApi productsApi;

    @Test
    void getProductsByFilter_shouldReturnProducts() {
        // Arrange
        ProductFilter filter = ProductFilter.builder()
                .gtin("04670000000000")
                .limit(10)
                .build();

        ProductListResponse mockResponse = new ProductListResponse();
        mockResponse.setResults(List.of(new ProductInfo()));

        when(authService.getAuthToken()).thenReturn("mock-token");
        when(restTemplate.exchange(
                anyString(),
                eq(HttpMethod.GET),
                any(),
                eq(ProductListResponse.class))
        ).thenReturn(new ResponseEntity<>(mockResponse, HttpStatus.OK));

        // Act
        List<ProductInfo> result = productsApi.getProductsByFilter(filter);

        // Assert
        assertNotNull(result);
        assertEquals(1, result.size());

        // Verify interactions
        verify(authService).getAuthToken();
        verify(restTemplate).exchange(
                contains("/facade/identifytools/listV2"),
                eq(HttpMethod.GET),
                any(),
                eq(ProductListResponse.class)
        );
    }

    @Test
    void getProductsByFilter_shouldHandleEmptyFilter() {
        // Arrange
        ProductFilter filter = ProductFilter.builder().build();

        ProductListResponse mockResponse = new ProductListResponse();
        mockResponse.setResults(List.of());

        when(authService.getAuthToken()).thenReturn("mock-token");
        when(restTemplate.exchange(
                anyString(),
                eq(HttpMethod.GET),
                any(),
                eq(ProductListResponse.class))
        ).thenReturn(new ResponseEntity<>(mockResponse, HttpStatus.OK));

        // Act
        List<ProductInfo> result = productsApi.getProductsByFilter(filter);

        // Assert
        assertNotNull(result);
        assertTrue(result.isEmpty());
    }
}