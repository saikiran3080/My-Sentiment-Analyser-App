package com.sentiment_analyzer.service;

import com.sentiment_analyzer.entity.SentimentRecord;
import com.sentiment_analyzer.repository.SentimentRepository;
import lombok.RequiredArgsConstructor;
import org.json.JSONArray;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.DeleteMapping;
import reactor.core.publisher.Mono;

@Service

public class SentimentService {

    private  final  SentimentRepository repo;

    private final HuggingFaceService huggingFaceService;

    @Autowired
    public SentimentService(SentimentRepository repo, HuggingFaceService huggingFaceService) {
        this.repo = repo;
        this.huggingFaceService = huggingFaceService;
    }

    public Mono<SentimentRecord> analyze(String text) {

        return huggingFaceService.analyze(text)
                .map(response -> {

                    JSONArray arr = new JSONArray(response).getJSONArray(0);

                    // pick highest score among POSITIVE / NEGATIVE / NEUTRAL
                    JSONObject best = arr.toList().stream()
                            .map(o -> new JSONObject((java.util.Map) o))
                            .max((a, b) -> Double.compare(a.getDouble("score"), b.getDouble("score")))
                            .orElse(arr.getJSONObject(0));

                    String label = best.getString("label");
                    double score = best.getDouble("score");

                    SentimentRecord record = new SentimentRecord();
                    record.setText(text);
                    record.setSentiment(label);
                    record.setConfidence(score);

                    repo.save(record);

                    return record;
                });
    }

    public java.util.List<SentimentRecord> getAll() {
        return repo.findAll();
    }


    public void deleteById(Long id) {
        repo.deleteById(id);
    }

    public void deleteAll() {
        repo.deleteAll();
    }
}
