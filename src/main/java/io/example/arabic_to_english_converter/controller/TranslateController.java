package io.example.arabic_to_english_converter.controller;

import io.example.arabic_to_english_converter.service.TranslateService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
public class TranslateController {

    @Autowired
    private TranslateService translateService;

    @PostMapping("/translate")
    public ResponseEntity<Map<String, String>> translate(@RequestParam String text,
                                                         @RequestParam String sourceLanguage,
                                                         @RequestParam String targetLanguage) {
        String translatedText = translateService.translate(text, sourceLanguage, targetLanguage);

        Map<String, String> response = new HashMap<>();
        response.put("source_language", sourceLanguage);
        response.put("target_language", targetLanguage);
        response.put("original_text", text);
        response.put("translated_text", translatedText);

        return new ResponseEntity<>(response, HttpStatus.OK);
    }
}
