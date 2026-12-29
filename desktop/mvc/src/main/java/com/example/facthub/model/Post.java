package com.example.facthub.model;
import java.time.LocalDateTime;
public record Post(Long postId, Long authorId, Long analysisResultId, String title, String content, String category, int viewCount, Types.PostStatus status, LocalDateTime createdAt, LocalDateTime updatedAt) {
    public Post update(String t, String c, String cat) { return new Post(postId, authorId, analysisResultId, t, c, cat, viewCount, status, createdAt, LocalDateTime.now()); }
    public Post delete() { return new Post(postId, authorId, analysisResultId, title, content, category, viewCount, Types.PostStatus.DELETED, createdAt, LocalDateTime.now()); }
    public Post hide() { return new Post(postId, authorId, analysisResultId, title, content, category, viewCount, Types.PostStatus.HIDDEN, createdAt, LocalDateTime.now()); }
    public Post viewed() { return new Post(postId, authorId, analysisResultId, title, content, category, viewCount + 1, status, createdAt, updatedAt); }
}
