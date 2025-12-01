package com.sentiment_analyzer.service;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.util.Map;

@Service

public class HuggingFaceService {

    @Value("${huggingface.api.key}")
    private String apiKey;

    private final WebClient webClient;

    @Autowired
    public HuggingFaceService(WebClient webClient) {
        this.webClient = webClient;
    }

    public Mono<String> analyze(String text) {

        Map<String, String> payload = Map.of("inputs", text);

        return webClient.post()
                .uri("https://router.huggingface.co/hf-inference/models/distilbert/distilbert-base-uncased-finetuned-sst-2-english")
                .header("Authorization", "Bearer " + apiKey)
                .header("Content-Type", "application/json")
                .bodyValue(payload)
                .retrieve()
                .bodyToMono(String.class);
    }
}
