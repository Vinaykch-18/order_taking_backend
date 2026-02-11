package com.example.ordertaking.controllers;

import com.example.ordertaking.dto.*;
import com.example.ordertaking.services.AuthService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/login")
    public ResponseEntity<ApiResponse<LoginResponse>> login(
            @RequestBody LoginRequest request) {

        LoginResponse loginResponse = authService.login(request);

        if (loginResponse.isSuccess()) {
            return ResponseEntity.ok(
                    new ApiResponse<>(200, "Login successful", loginResponse)
            );
        } else {
            return ResponseEntity.status(401)
                    .body(new ApiResponse<>(401, "Invalid credentials", null));
        }
    }
}
