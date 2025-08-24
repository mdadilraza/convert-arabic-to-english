package io.example.arabic_to_english_converter.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientResponseException;

import java.util.List;
import java.util.Map;

@Service
public class CloudTransliterationService {

    private final WebClient client;
    private final ObjectMapper mapper = new ObjectMapper();

    @Value("${translator.key}")
    private String key;

    @Value("${translator.region}")
    private String region;

    public CloudTransliterationService(WebClient translatorClient) {
        this.client = translatorClient;
    }

    /**
     * Microsoft Transliteration: Arabic (Arab) -> Latin (Latn)
     */
    public String transliterate(String text, String language, String fromScript, String toScript) {
        try {
            String json = client.post()
                    .uri(uri -> uri.path("/transliterate")
                            .queryParam("api-version", "3.0")
                            .queryParam("language", language)     // "ar"
                            .queryParam("fromScript", fromScript)  // "Arab"
                            .queryParam("toScript", toScript)      // "Latn"
                            .build())
                    .header("Ocp-Apim-Subscription-Key", key)
                    .header("Ocp-Apim-Subscription-Region", region)
                    .header("Content-Type", "application/json")
                    .bodyValue(List.of(Map.of("Text", text)))
                    .retrieve()
                    .bodyToMono(String.class)
                    .block();

            JsonNode root = mapper.readTree(json);

            if (root.isArray() && root.size() > 0 && root.get(0).has("text")) {
                return root.get(0).get("text").asText();  // "ahmad"
            } else {
                throw new RuntimeException("Unexpected response: " + json);
            }

        } catch (WebClientResponseException e) {
            throw new RuntimeException("Cloud transliteration failed: " + e.getResponseBodyAsString(), e);
        } catch (Exception e) {
            throw new RuntimeException("Cloud transliteration failed: " + e.getMessage(), e);
        }
    }


}
