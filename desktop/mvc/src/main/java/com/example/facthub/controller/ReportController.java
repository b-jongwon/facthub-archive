package com.example.facthub.controller;
import com.example.facthub.common.ApiResponse;
import com.example.facthub.dto.Requests;
import com.example.facthub.model.Report;
import com.example.facthub.service.ReportService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController @RequestMapping("/api/reports")
public class ReportController {
    private final ReportService service; public ReportController(ReportService service){this.service=service;}
    @PostMapping public ApiResponse<Report> create(@RequestHeader(value="X-User-Id", required=false) Long userId, @RequestBody @Valid Requests.ReportCreate r){ return ApiResponse.ok("신고 접수 성공", service.create(userId,r)); }
}
