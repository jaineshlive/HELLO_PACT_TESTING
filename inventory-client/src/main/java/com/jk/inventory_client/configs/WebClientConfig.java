package com.jk.inventory_client.configs;

import org.springframework.beans.factory.annotation.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
public class WebClientConfig {

    @Value("${inventory-service.baseurl}")
    private String baseUrl;

    @Bean
    public WebClient.Builder webClientBuilder() {
        return WebClient.builder();
    }

    @Bean
    public WebClient orderApiClient(WebClient.Builder builder) {
        return builder
                .baseUrl(baseUrl) // point to your API server
                .build();
    }
}
