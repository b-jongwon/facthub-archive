package com.example.facthub.model;
import java.time.LocalDateTime;
public record AnalysisRequest(Long requestId, Long userId, Types.AnalysisInputType inputType, String keyword, String url, Types.AnalysisStatus status, LocalDateTime requestedAt) {
    public AnalysisRequest status(Types.AnalysisStatus s) { return new AnalysisRequest(requestId, userId, inputType, keyword, url, s, requestedAt); }
}
