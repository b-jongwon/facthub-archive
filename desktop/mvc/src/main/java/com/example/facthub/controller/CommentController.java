package com.example.facthub.controller;
import com.example.facthub.common.ApiResponse;
import com.example.facthub.dto.Requests;
import com.example.facthub.model.Comment;
import com.example.facthub.service.CommentService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
public class CommentController {
    private final CommentService service; public CommentController(CommentService service){this.service=service;}
    @GetMapping("/api/posts/{postId}/comments") public ApiResponse<List<Comment>> list(@PathVariable Long postId){ return ApiResponse.ok("댓글 목록 조회 성공", service.list(postId)); }
    @PostMapping("/api/posts/{postId}/comments") public ApiResponse<Comment> create(@RequestHeader(value="X-User-Id", required=false) Long userId, @PathVariable Long postId, @RequestBody @Valid Requests.CommentCreate r){ return ApiResponse.ok("댓글 작성 성공", service.create(userId,postId,r)); }
    @PutMapping("/api/comments/{id}") public ApiResponse<Comment> update(@RequestHeader(value="X-User-Id", required=false) Long userId, @PathVariable Long id, @RequestBody @Valid Requests.CommentCreate r){ return ApiResponse.ok("댓글 수정 성공", service.update(userId,id,r)); }
    @DeleteMapping("/api/comments/{id}") public ApiResponse<Void> delete(@RequestHeader(value="X-User-Id", required=false) Long userId, @PathVariable Long id){ service.delete(userId,id); return ApiResponse.ok("댓글 삭제 성공", null); }
}
