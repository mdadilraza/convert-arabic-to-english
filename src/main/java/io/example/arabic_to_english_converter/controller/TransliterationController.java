package io.example.arabic_to_english_converter.controller;


import io.example.arabic_to_english_converter.service.CloudTransliterationService;
import io.example.arabic_to_english_converter.service.OfflineTransliterationService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/transliteration")
public class TransliterationController {

    private final CloudTransliterationService cloud;
    private final OfflineTransliterationService offline;

    public TransliterationController(CloudTransliterationService cloud,
                                     OfflineTransliterationService offline) {
        this.cloud = cloud;
        this.offline = offline;
    }

    // Microsoft API (online)
    @PostMapping("/cloud")
    public ResponseEntity<Map<String, String>> cloudTransliterate(
            @RequestParam String text,
            @RequestParam(defaultValue = "ar") String language,
            @RequestParam(defaultValue = "Arab") String fromScript,
            @RequestParam(defaultValue = "Latn") String toScript) {

        String out = cloud.transliterate(text, language, fromScript, toScript);
        return ResponseEntity.ok(Map.of(
                "original_text", text,
                "translated_text", out,
                "source_language", language,
                "target_language", "latin",           // transliteration → Latin; you can still label "en"
                "from_script", fromScript,
                "to_script", toScript
        ));
    }

    // ICU4J (offline)
    @PostMapping("/offline")
    public ResponseEntity<Map<String, String>> offlineTransliterate(@RequestParam String text) {
        String out = offline.transliterate(text);
        return ResponseEntity.ok(Map.of(
                "original_text", text,
                "translated_text", out,
                "source_language", "ar",
                "target_language", "en",
                "method", "ICU4J"
        ));
    }
}

