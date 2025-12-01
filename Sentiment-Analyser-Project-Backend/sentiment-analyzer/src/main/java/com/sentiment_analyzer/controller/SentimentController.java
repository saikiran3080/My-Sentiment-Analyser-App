package com.sentiment_analyzer.controller;


import com.sentiment_analyzer.entity.SentimentRecord;
import com.sentiment_analyzer.service.SentimentService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/sentiment")
@CrossOrigin(origins = "http://localhost:5173") // React port
public class SentimentController {
    private final SentimentService service;

    @Autowired
    public SentimentController(SentimentService service) {
        this.service = service;
    }

    @PostMapping("/analyze")
    public ResponseEntity<SentimentRecord> analyze(@RequestBody Map<String, String> request)
            throws IOException, InterruptedException {
        return ResponseEntity.ok(service.analyze(request.get("text")).block());
    }

    @GetMapping("/history")
    public ResponseEntity<List<SentimentRecord>> getAll() {

        return ResponseEntity.ok(service.getAll());
    }

    @DeleteMapping("/history/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable Long id) {
        service.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/history")
    public ResponseEntity<Void> deleteAll() {
        service.deleteAll();
        return ResponseEntity.noContent().build();
    }

}
