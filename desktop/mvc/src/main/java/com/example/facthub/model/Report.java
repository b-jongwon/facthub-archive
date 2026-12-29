package com.example.facthub.model;
import java.time.LocalDateTime;
public record Report(Long reportId, Long reporterId, Types.TargetType targetType, Long targetId, String reason, String detail, Types.ReportStatus status, LocalDateTime createdAt) {
    public Report accept() { return new Report(reportId, reporterId, targetType, targetId, reason, detail, Types.ReportStatus.ACCEPTED, createdAt); }
    public Report reject() { return new Report(reportId, reporterId, targetType, targetId, reason, detail, Types.ReportStatus.REJECTED, createdAt); }
    public Report resolve() { return new Report(reportId, reporterId, targetType, targetId, reason, detail, Types.ReportStatus.RESOLVED, createdAt); }
}
