package com.healthcare.prescription.integration;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Slf4j @Service
public class OpenAiSummaryService {
    @Value("${openai.enabled:false}") private boolean enabled;
    @Value("${openai.api-key:demo}") private String apiKey;

    public String generateSummary(String diagnosis, String medications) {
        if (!enabled) return null;
        log.info("OpenAI summary for diagnosis={}", diagnosis);
        return "AI Summary: Patient diagnosed with " + diagnosis + ". Medications prescribed.";
    }
}
