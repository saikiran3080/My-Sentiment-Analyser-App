package com.sentiment_analyzer.repository;

import com.sentiment_analyzer.entity.SentimentRecord;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SentimentRepository extends JpaRepository<SentimentRecord ,Long> {
}
