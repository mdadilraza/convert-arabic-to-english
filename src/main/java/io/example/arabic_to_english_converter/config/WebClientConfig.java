package io.example.arabic_to_english_converter.config;


import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
public class WebClientConfig {

    @Bean
    WebClient translatorClient() String baseUrl) {
        return WebClient.builder().baseUrl(baseUrl).build();
    }
}

