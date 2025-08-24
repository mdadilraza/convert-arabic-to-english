package io.example.arabic_to_english_converter.service;

import io.example.arabic_to_english_converter.controller.TransliterationController;
import org.springframework.stereotype.Service;
import com.ibm.icu.text.Transliterator;


@Service
public class OfflineTransliterationService {

    // "Arabic-Latin" keeps diacritics where applicable.
    // To force plain ASCII, chain rules: "Arabic-Latin; NFD; [:Nonspacing Mark:] Remove; NFC"
    private final Transliterator transliterator =
            Transliterator.getInstance("Arabic-Latin; NFD; [:Nonspacing Mark:] Remove; NFC");

    public String transliterate(String text) {
        return transliterator.transliterate(text);
    }
}

