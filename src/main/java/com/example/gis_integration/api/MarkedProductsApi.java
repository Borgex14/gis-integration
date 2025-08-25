package com.example.gis_integration.api;

import com.example.gis_integration.auth.AuthService;
import com.example.gis_integration.model.MarkedProductFilter;
import com.example.gis_integration.model.MarkedProductInfo;
import com.example.gis_integration.model.MarkedProductListResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MarkedProductsApi {
    private final RestTemplate restTemplate;
    private final AuthService authService;

    @Value("${gis.mt.base-url}")
    private String baseUrl;

    public MarkedProductInfo getMarkedProductInfo(String cis) {
        HttpHeaders headers = createHeaders();

        ResponseEntity<MarkedProductInfo> response = restTemplate.exchange(
                baseUrl + "/facade/marked_products/{cis}",
                HttpMethod.GET,
                new HttpEntity<>(headers),
                MarkedProductInfo.class,
                cis);

        return response.getBody();
    }

    public List<MarkedProductInfo> getMarkedProductsByFilter(MarkedProductFilter filter) {
        HttpHeaders headers = createHeaders();
        UriComponentsBuilder builder = UriComponentsBuilder
                .fromHttpUrl(baseUrl + "/facade/marked_products/listV2");

        if (filter != null && filter.getParams() != null) {
            filter.getParams().forEach(builder::queryParam);
        }

        ResponseEntity<MarkedProductListResponse> response = restTemplate.exchange(
                builder.toUriString(),
                HttpMethod.GET,
                new HttpEntity<>(headers),
                MarkedProductListResponse.class);

        return response.getBody().getResults();
    }

    private HttpHeaders createHeaders() {
        HttpHeaders headers = new HttpHeaders();
        headers.set("Authorization", "Bearer " + authService.getAuthToken());
        headers.setAccept(List.of(MediaType.APPLICATION_JSON));
        return headers;
    }
}