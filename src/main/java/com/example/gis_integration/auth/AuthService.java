package com.example.gis_integration.auth;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestTemplate;

import java.util.Map;

@Service
public class AuthService {

    @Value("${gis-mt.auth.url}")
    private String authUrl;

    @Value("${gis-mt.auth.client-id}")
    private String clientId;

    @Value("${gis-mt.auth.client-secret}")
    private String clientSecret;

    private final TokenCache tokenCache;
    private final RestTemplate restTemplate;

    public AuthService(TokenCache tokenCache, RestTemplate restTemplate) {
        this.tokenCache = tokenCache;
        this.restTemplate = restTemplate;
    }

    public String getAccessToken() {
        String cachedToken = tokenCache.getToken();
        if (cachedToken != null && !tokenCache.isTokenExpired()) {
            return cachedToken;
        }

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_FORM_URLENCODED);

        MultiValueMap<String, String> body = new LinkedMultiValueMap<>();
        body.add("grant_type", "client_credentials");
        body.add("client_id", clientId);
        body.add("client_secret", clientSecret);

        HttpEntity<MultiValueMap<String, String>> request = new HttpEntity<>(body, headers);

        try {
            ResponseEntity<Map> response = restTemplate.postForEntity(authUrl, request, Map.class);
            if (response.getStatusCode() == HttpStatus.OK && response.getBody() != null) {
                String accessToken = (String) response.getBody().get("access_token");
                Integer expiresIn = (Integer) response.getBody().get("expires_in");
                tokenCache.setToken(accessToken, expiresIn);
                return accessToken;
            }
        } catch (Exception e) {
            throw new RuntimeException("Failed to obtain access token", e);
        }

        throw new RuntimeException("Authentication failed");
    }

    public String getAuthToken() {
        return getAccessToken();
    }
}