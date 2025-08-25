package com.example.gis_integration.api;

import com.example.gis_integration.auth.AuthService;
import com.example.gis_integration.model.ProductFilter;
import com.example.gis_integration.model.ProductInfo;
import com.example.gis_integration.model.ProductListResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import java.util.List;

@Service
@RequiredArgsConstructor
public class IdentifyToolsApi {
    private final RestTemplate restTemplate;
    private final AuthService authService;

    @Value("${gis.mt.base-url}")
    private String baseUrl;

    public ProductInfo getProductInfoByCis(String cis) {
        try {
            HttpHeaders headers = createHeaders();

            ResponseEntity<ProductInfo> response = restTemplate.exchange(
                    baseUrl + "/facade/identifytools/{cis}",
                    HttpMethod.GET,
                    new HttpEntity<>(headers),
                    ProductInfo.class,
                    cis);

            if (response.getStatusCode() == HttpStatus.OK && response.getBody() != null) {
                return response.getBody();
            } else {
                throw new RuntimeException("Failed to get product info for CIS: " + cis);
            }
        } catch (Exception e) {
            throw new RuntimeException("Error getting product info for CIS: " + cis, e);
        }
    }

    public List<ProductInfo> getProductsByFilter(ProductFilter filter) {
        HttpHeaders headers = createHeaders();
        UriComponentsBuilder builder = UriComponentsBuilder
                .fromHttpUrl(baseUrl + "/facade/identifytools/listV2");

        if (filter != null && filter.getParams() != null) {
            filter.getParams().forEach(builder::queryParam);
        }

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
        return headers;
    }
}