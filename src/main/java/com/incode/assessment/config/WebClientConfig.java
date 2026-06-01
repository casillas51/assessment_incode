package com.incode.assessment.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
public class WebClientConfig {

    @Bean
    public WebClient freeWebClient(@Value("${client.base-url}") String freeBaseUrl) {
        return WebClient.builder().baseUrl(freeBaseUrl).build();
    }

    @Bean
    public WebClient premiumWebClient(@Value("${client.base-url}") String premiumBaseUrl) {
        return WebClient.builder().baseUrl(premiumBaseUrl).build();
    }

}
