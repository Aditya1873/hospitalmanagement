package com.hms.hms_backend.service;

import com.hms.hms_backend.dto.LoginRequest;
import com.hms.hms_backend.dto.RegisterRequest;
import com.hms.hms_backend.dto.AdminRegisterRequest;
import org.springframework.http.ResponseEntity;

import java.util.Map;

public interface AuthService {

    ResponseEntity<Map<String, Object>> registerPatient(RegisterRequest request);

    ResponseEntity<Map<String, Object>> registerAdmin(AdminRegisterRequest request);

    ResponseEntity<Map<String, Object>> login(LoginRequest request);
}
