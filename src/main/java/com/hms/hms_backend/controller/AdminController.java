package com.hms.hms_backend.controller;

import com.hms.hms_backend.dto.AdminRegisterRequest;
import com.hms.hms_backend.dto.DoctorRegisterRequest;
import com.hms.hms_backend.service.AdminService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin")
@RequiredArgsConstructor
@CrossOrigin
public class AdminController {

    private final AdminService adminService;

    @PostMapping("/create")
    public ResponseEntity<?> createAdmin(@RequestBody AdminRegisterRequest request) {
        return adminService.createAdmin(request);
    }

    // ⭐ NEW — Add doctor by Admin
    @PostMapping("/doctor/add")
    public ResponseEntity<?> addDoctor(@RequestBody DoctorRegisterRequest request) {
        return adminService.addDoctor(request);
    }

    @GetMapping("/patients")
    public ResponseEntity<?> getAllPatients() {
        return adminService.getAllPatients();
    }

    @GetMapping("/doctors")
    public ResponseEntity<?> getAllDoctors() {
        return adminService.getAllDoctors();
    }

    @GetMapping("/appointments")
    public ResponseEntity<?> getAllAppointments() {
        return adminService.getAllAppointments();
    }

    @GetMapping("/bills")
    public ResponseEntity<?> getAllBills() {
        return adminService.getAllBills();
    }

    @GetMapping("/dashboard")
    public ResponseEntity<?> getDashboardStats() {
        return adminService.getDashboardStats();
    }
}
