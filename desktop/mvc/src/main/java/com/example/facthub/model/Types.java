package com.example.facthub.model;

public final class Types {
    private Types() {}
    public enum UserRole { USER, ADMIN }
    public enum UserStatus { ACTIVE, SUSPENDED, DELETED }
    public enum PostStatus { PUBLISHED, HIDDEN, DELETED }
    public enum CommentStatus { PUBLISHED, HIDDEN, DELETED }
    public enum AnalysisInputType { TOPIC, NEWS_URL, YOUTUBE_URL }
    public enum AnalysisStatus { REQUESTED, PROCESSING, COMPLETED, FAILED }
    public enum SourceType { NEWS, YOUTUBE }
    public enum TargetType { POST, COMMENT, ANALYSIS_RESULT }
    public enum ReportStatus { PENDING, ACCEPTED, REJECTED, RESOLVED }
}
