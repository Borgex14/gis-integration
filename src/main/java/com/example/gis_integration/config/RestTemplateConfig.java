package com.example.gis_integration.config;

import com.example.gis_integration.exception.GisMtErrorHandler;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;

@Configuration
public class RestTemplateConfig {

    @Bean
    public RestTemplate restTemplate() {
        RestTemplate restTemplate = new RestTemplate();
        restTemplate.setErrorHandler(new GisMtErrorHandler());
        return restTemplate;
    }

    @Bean
    public GisMtErrorHandler gisMtErrorHandler() {
        return new GisMtErrorHandler();
    }
}