package com.example.facthub.controller;
import com.example.facthub.common.ApiResponse;
import com.example.facthub.dto.Requests;
import com.example.facthub.model.*;
import com.example.facthub.service.AdminService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController @RequestMapping("/api/admin")
public class AdminController {
    private final AdminService service; public AdminController(AdminService service){this.service=service;}
    @GetMapping("/reports") public ApiResponse<List<Report>> reports(@RequestHeader(value="X-User-Id", required=false) Long id, @RequestHeader(value="X-Role", required=false) String role){ return ApiResponse.ok("신고 목록 조회 성공", service.reportList(id,role)); }
    @PostMapping("/reports/{reportId}/process") public ApiResponse<Report> process(@RequestHeader(value="X-User-Id", required=false) Long id, @RequestHeader(value="X-Role", required=false) String role, @PathVariable Long reportId, @RequestBody @Valid Requests.ReportProcess r){ return ApiResponse.ok("신고 처리 성공", service.processReport(id,role,reportId,r.action())); }
    @PatchMapping("/users/{userId}/status") public ApiResponse<User> status(@RequestHeader(value="X-User-Id", required=false) Long id, @RequestHeader(value="X-Role", required=false) String role, @PathVariable Long userId, @RequestBody @Valid Requests.UserStatusChange r){ return ApiResponse.ok("사용자 상태 변경 성공", service.changeUserStatus(id,role,userId,r.status())); }
    @PatchMapping("/analysis/{resultId}/hide") public ApiResponse<Void> hide(@RequestHeader(value="X-User-Id", required=false) Long id, @RequestHeader(value="X-Role", required=false) String role, @PathVariable Long resultId){ service.hideAnalysis(id,role,resultId); return ApiResponse.ok("분석 결과 숨김 처리 성공", null); }
}
