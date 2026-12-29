package com.example.facthub.model;
import java.time.LocalDateTime;
public record User(Long userId, String email, String password, String nickname, Types.UserRole role, Types.UserStatus status, LocalDateTime createdAt) {
    public User changeStatus(Types.UserStatus newStatus) { return new User(userId, email, password, nickname, role, newStatus, createdAt); }
}
