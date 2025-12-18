package com.hms.hms_backend.service.impl;

import com.hms.hms_backend.dto.AdminRegisterRequest;
import com.hms.hms_backend.dto.DoctorRegisterRequest;
import com.hms.hms_backend.model.Doctor;
import com.hms.hms_backend.model.User;
import com.hms.hms_backend.repository.*;
import com.hms.hms_backend.service.AdminService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class AdminServiceImpl implements AdminService {

    private final UserRepository userRepository;
    private final PatientRepository patientRepository;
    private final DoctorRepository doctorRepository;
    private final AppointmentRepository appointmentRepository;
    private final BillRepository billRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public ResponseEntity<?> createAdmin(AdminRegisterRequest request) {

        if (userRepository.existsByEmail(request.getEmail())) {
            return ResponseEntity.badRequest().body("Email already exists");
        }

        User admin = User.builder()
                .fullName(request.getFullName())
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .role(User.Role.ROLE_ADMIN)
                .active(true)
                .build();

        userRepository.save(admin);

        return ResponseEntity.ok("Admin created successfully!");
    }

    @Override
    public ResponseEntity<?> addDoctor(DoctorRegisterRequest request) {

        if (userRepository.existsByEmail(request.getEmail())) {
            return ResponseEntity.badRequest().body("Email already exists");
        }

        // Create doctor user
        User doctorUser = User.builder()
                .fullName(request.getFullName())
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .role(User.Role.ROLE_DOCTOR)
                .active(true)
                .build();

        userRepository.save(doctorUser);

        // Create doctor profile
        Doctor doctor = Doctor.builder()
                .user(doctorUser)
                .specialization(request.getSpecialization())
                .experience(request.getExperience())
                .phone(request.getPhone())
                .available(true)
                .build();

        doctorRepository.save(doctor);

        Map<String, Object> response = new HashMap<>();
        response.put("message", "Doctor added successfully!");
        response.put("doctorId", doctor.getId());

        return ResponseEntity.ok(response);
    }

    @Override
    public ResponseEntity<?> getAllPatients() {
        return ResponseEntity.ok(patientRepository.findAll());
    }

    @Override
    public ResponseEntity<?> getAllDoctors() {
        return ResponseEntity.ok(doctorRepository.findAll());
    }

    @Override
    public ResponseEntity<?> getAllAppointments() {
        return ResponseEntity.ok(appointmentRepository.findAll());
    }

    @Override
    public ResponseEntity<?> getAllBills() {
        return ResponseEntity.ok(billRepository.findAll());
    }

    @Override
    public ResponseEntity<?> getDashboardStats() {

        long totalPatients = patientRepository.count();
        long totalDoctors = doctorRepository.count();
        long totalAppointments = appointmentRepository.count();
        long totalBills = billRepository.count();

        double totalRevenue = billRepository.findAll().stream()
                .filter(bill -> bill.getStatus().name().equals("PAID"))
                .mapToDouble(bill -> bill.getConsultationFee() + bill.getTestCharges())
                .sum();

        Map<String, Object> stats = new HashMap<>();
        stats.put("totalPatients", totalPatients);
        stats.put("totalDoctors", totalDoctors);
        stats.put("totalAppointments", totalAppointments);
        stats.put("totalBills", totalBills);
        stats.put("totalRevenue", totalRevenue);

        return ResponseEntity.ok(stats);
    }
}
