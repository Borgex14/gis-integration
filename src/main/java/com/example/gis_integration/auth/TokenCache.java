package com.example.gis_integration.auth;

import lombok.Getter;
import org.springframework.stereotype.Component;
import java.time.LocalDateTime;

@Component
public class TokenCache {
    @Getter
    private String token;
    private LocalDateTime expirationTime;

    public void setToken(String token, Integer expiresIn) {
        this.token = token;
        this.expirationTime = LocalDateTime.now().plusSeconds(expiresIn - 60);
    }

    public boolean isTokenExpired() {
        return expirationTime == null || LocalDateTime.now().isAfter(expirationTime);
    }
}