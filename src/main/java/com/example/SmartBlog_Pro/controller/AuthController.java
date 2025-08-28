package com.example.SmartBlog_Pro.controller;

import com.example.SmartBlog_Pro.dto.AuthRequest;
import com.example.SmartBlog_Pro.dto.AuthResponse;
import com.example.SmartBlog_Pro.dto.RefreshTokenRequest;
import com.example.SmartBlog_Pro.dto.RegisterRequest;
import com.example.SmartBlog_Pro.entity.AppUser;
import com.example.SmartBlog_Pro.service.AppUserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AppUserService authService;

    public AuthController(AppUserService authService) {
        this.authService = authService;
    }


    // Registration endpoint
    @PostMapping("/register")
    public ResponseEntity<AuthResponse> register(@RequestBody RegisterRequest request) {
        AuthResponse response = authService.register(request);
        return ResponseEntity.ok(response);
    }

    // Login endpoint
    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody AuthRequest request) {
        AuthResponse response = authService.login(request);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/refresh")
    public ResponseEntity<AuthResponse> refresh(@RequestBody RefreshTokenRequest refreshToken){
        AuthResponse response = authService.refreshAccessToken(refreshToken.getRefreshToken());
        return  new ResponseEntity<>(response , HttpStatus.OK);

    }
}
