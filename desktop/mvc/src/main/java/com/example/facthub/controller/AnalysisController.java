package com.example.facthub.controller;
import com.example.facthub.common.ApiResponse;
import com.example.facthub.dto.Requests;
import com.example.facthub.model.*;
import com.example.facthub.service.*;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController @RequestMapping("/api/analysis")
public class AnalysisController {
    private final AnalysisService service; private final PostService postService;
    public AnalysisController(AnalysisService service, PostService postService){this.service=service; this.postService=postService;}
    @PostMapping("/request") public ApiResponse<AnalysisResult> request(@RequestHeader(value="X-User-Id", required=false) Long userId, @RequestBody @Valid Requests.AnalysisCreate r){ return ApiResponse.ok("AI 분석 요청 성공", service.request(userId,r)); }
    @GetMapping("/{id}") public ApiResponse<AnalysisResult> get(@PathVariable Long id){ return ApiResponse.ok("분석 결과 조회 성공", service.get(id)); }
    @PostMapping("/{id}/save") public ApiResponse<Bookmark> save(@RequestHeader(value="X-User-Id", required=false) Long userId, @PathVariable Long id){ return ApiResponse.ok("분석 결과 저장 성공", service.save(userId,id)); }
    @PostMapping("/{id}/post") public ApiResponse<Post> postWithAnalysis(@RequestHeader(value="X-User-Id", required=false) Long userId, @PathVariable Long id, @RequestBody @Valid Requests.PostCreate r){ service.get(id); Requests.PostCreate req=new Requests.PostCreate(r.title(), r.content(), r.category(), id); return ApiResponse.ok("분석 결과 기반 게시글 작성 성공", postService.create(userId, req)); }
}
