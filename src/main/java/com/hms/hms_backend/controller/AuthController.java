package com.hms.hms_backend.controller;

import com.hms.hms_backend.dto.AdminRegisterRequest;
import com.hms.hms_backend.dto.LoginRequest;
import com.hms.hms_backend.dto.RegisterRequest;
import com.hms.hms_backend.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
@CrossOrigin
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<?> registerPatient(@RequestBody RegisterRequest request) {
        return authService.registerPatient(request);
    }

    @PostMapping("/register-admin")
    public ResponseEntity<?> registerAdmin(@RequestBody AdminRegisterRequest request) {
        return authService.registerAdmin(request);
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {
        return authService.login(request);
    }
}
