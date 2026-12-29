package com.example.facthub.dto;
import com.example.facthub.model.Types;
import jakarta.validation.constraints.*;

public final class Requests {
    private Requests() {}
    public record Register(@Email @NotBlank String email, @Size(min=6) @NotBlank String password, @NotBlank String nickname) {}
    public record Login(@Email @NotBlank String email, @NotBlank String password) {}
    public record PostCreate(@NotBlank String title, @NotBlank String content, String category, Long analysisResultId) {}
    public record PostUpdate(@NotBlank String title, @NotBlank String content, String category) {}
    public record CommentCreate(@NotBlank String content) {}
    public record AnalysisCreate(@NotNull Types.AnalysisInputType inputType, String keyword, String url) {}
    public record ReportCreate(@NotNull Types.TargetType targetType, @NotNull Long targetId, @NotBlank String reason, String detail) {}
    public record ReportProcess(@NotBlank String action) {}
    public record UserStatusChange(@NotNull Types.UserStatus status) {}
}
