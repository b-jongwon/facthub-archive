package com.example.facthub.model;
import java.time.LocalDateTime;
public record ContentSource(Long sourceId, Long analysisResultId, Types.SourceType sourceType, String title, String url, String providerName, String extractedText, LocalDateTime publishedAt) {}
