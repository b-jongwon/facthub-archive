package com.example.facthub.model;
import java.time.LocalDateTime;
import java.util.List;
public record AnalysisResult(Long resultId, Long requestId, String title, String summary, String facts, String claims, String opinions, String issues, String reliabilityNote, List<Long> contentSourceIds, boolean hidden, LocalDateTime createdAt) {
    public AnalysisResult hide() { return new AnalysisResult(resultId, requestId, title, summary, facts, claims, opinions, issues, reliabilityNote, contentSourceIds, true, createdAt); }
}
