package com.example.facthub.model;
import java.time.LocalDateTime;
public record Comment(Long commentId, Long postId, Long authorId, String content, Types.CommentStatus status, LocalDateTime createdAt, LocalDateTime updatedAt) {
    public Comment update(String c) { return new Comment(commentId, postId, authorId, c, status, createdAt, LocalDateTime.now()); }
    public Comment delete() { return new Comment(commentId, postId, authorId, content, Types.CommentStatus.DELETED, createdAt, LocalDateTime.now()); }
    public Comment hide() { return new Comment(commentId, postId, authorId, content, Types.CommentStatus.HIDDEN, createdAt, LocalDateTime.now()); }
}
