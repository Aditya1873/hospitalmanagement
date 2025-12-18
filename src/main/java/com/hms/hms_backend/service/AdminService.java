package com.hms.hms_backend.service;

import com.hms.hms_backend.dto.AdminRegisterRequest;
import com.hms.hms_backend.dto.DoctorRegisterRequest;
import org.springframework.http.ResponseEntity;

public interface AdminService {

    ResponseEntity<?> createAdmin(AdminRegisterRequest request);

    ResponseEntity<?> addDoctor(DoctorRegisterRequest request);

    ResponseEntity<?> getAllPatients();

    ResponseEntity<?> getAllDoctors();

    ResponseEntity<?> getAllAppointments();

    ResponseEntity<?> getAllBills();

    ResponseEntity<?> getDashboardStats();
}
