package com.example.facthub.controller;
import com.example.facthub.common.ApiResponse;
import com.example.facthub.dto.Requests;
import com.example.facthub.model.Post;
import com.example.facthub.service.PostService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController @RequestMapping("/api/posts")
public class PostController {
    private final PostService service; public PostController(PostService service){this.service=service;}
    @GetMapping public ApiResponse<List<Post>> list(){ return ApiResponse.ok("게시글 목록 조회 성공", service.list()); }
    @GetMapping("/{id}") public ApiResponse<Post> get(@PathVariable Long id){ return ApiResponse.ok("게시글 상세 조회 성공", service.get(id)); }
    @PostMapping public ApiResponse<Post> create(@RequestHeader(value="X-User-Id", required=false) Long userId, @RequestBody @Valid Requests.PostCreate r){ return ApiResponse.ok("게시글 작성 성공", service.create(userId,r)); }
    @PutMapping("/{id}") public ApiResponse<Post> update(@RequestHeader(value="X-User-Id", required=false) Long userId, @PathVariable Long id, @RequestBody @Valid Requests.PostUpdate r){ return ApiResponse.ok("게시글 수정 성공", service.update(userId,id,r)); }
    @DeleteMapping("/{id}") public ApiResponse<Void> delete(@RequestHeader(value="X-User-Id", required=false) Long userId, @PathVariable Long id){ service.delete(userId,id); return ApiResponse.ok("게시글 삭제 성공", null); }
}
