package com.example.gis_integration.api;

import com.example.gis_integration.auth.AuthService;
import com.example.gis_integration.model.ProductFilter;
import com.example.gis_integration.model.ProductInfo;
import com.example.gis_integration.model.ProductListResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import org.springframework.http.*;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductsApi {
    private final RestTemplate restTemplate;
    private final AuthService authService;

    @Value("${gis.mt.base-url}")
    private String baseUrl;

    public List<ProductInfo> getProductsByFilter(ProductFilter filter) {
        HttpHeaders headers = createHeaders();
        UriComponentsBuilder builder = UriComponentsBuilder
                .fromHttpUrl(baseUrl + "/facade/identifytools/listV2");

        filter.getParams().forEach(builder::queryParam);

        ResponseEntity<ProductListResponse> response = restTemplate.exchange(
                builder.toUriString(),
                HttpMethod.GET,
                new HttpEntity<>(headers),
                ProductListResponse.class);

        return response.getBody().getResults();
    }

    private HttpHeaders createHeaders() {
        HttpHeaders headers = new HttpHeaders();
        headers.set("Authorization", "Bearer " + authService.getAuthToken());
        headers.setAccept(List.of(MediaType.APPLICATION_JSON));
        headers.setContentType(MediaType.APPLICATION_JSON);
        return headers;
    }
}
