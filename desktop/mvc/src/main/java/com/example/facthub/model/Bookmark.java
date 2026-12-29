package com.example.facthub.model;
import java.time.LocalDateTime;
public record Bookmark(Long bookmarkId, Long userId, Types.TargetType targetType, Long targetId, LocalDateTime createdAt) {}
