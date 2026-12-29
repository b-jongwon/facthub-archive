package com.example.facthub.controller;
import com.example.facthub.common.ApiResponse;
import com.example.facthub.dto.Requests;
import com.example.facthub.model.User;
import com.example.facthub.service.UserService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController @RequestMapping("/api/users")
public class UserController {
    private final UserService service; public UserController(UserService service){this.service=service;}
    @PostMapping("/register") public ApiResponse<User> register(@RequestBody @Valid Requests.Register r){ return ApiResponse.ok("회원가입 성공", service.register(r)); }
    @PostMapping("/login") public ApiResponse<User> login(@RequestBody @Valid Requests.Login r){ return ApiResponse.ok("로그인 성공", service.login(r)); }
    @PostMapping("/logout") public ApiResponse<Void> logout(){ return ApiResponse.ok("로그아웃 성공", null); }
}
