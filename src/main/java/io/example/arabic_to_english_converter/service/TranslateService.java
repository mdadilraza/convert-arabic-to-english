package io.example.arabic_to_english_converter.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientResponseException;

import java.util.List;
import java.util.Map;
@Service
public class TranslateService{
    private final WebClient webClient;



    public TranslateService(WebClient.Builder builder) {
        this.webClient = builder
                .baseUrl("https://api.cognitive.microsofttranslator.com")
                .build();
    }

    public String translate(String text, String sourceLang, String targetLang) {
        if (sourceLang == null || sourceLang.isBlank()) {
            sourceLang = "ar"; // Default Arabic
        }
        if (targetLang == null || targetLang.isBlank()) {
            targetLang = "en"; // Default English
        }

        try {
            String finalSourceLang = sourceLang;
            String finalTargetLang = targetLang;
            String jsonResponse = webClient.post()
                    .uri(uriBuilder -> uriBuilder
                            .path("/translate")
                            .queryParam("api-version", "3.0")
                            .queryParam("from", finalSourceLang)
                            .queryParam("to",finalTargetLang)
                            .build())
                    .header("Ocp-Apim-Subscription-Key", AZURE_KEY)
                    .header("Ocp-Apim-Subscription-Region", AZURE_REGION)
                    .header("Content-Type", "application/json")
                    .bodyValue(List.of(Map.of("Text", text)))
                    .retrieve()
                    .bodyToMono(String.class)
                    .block();

            ObjectMapper objectMapper = new ObjectMapper();
            JsonNode root = objectMapper.readTree(jsonResponse);
            return root.get(0).get("translations").get(0).get("text").asText();

        } catch (WebClientResponseException e) {
            return "Translation failed: " + e.getResponseBodyAsString();
        } catch (Exception e) {
            return "An error occurred: " + e.getMessage();
        }
    }

}


