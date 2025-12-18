package com.hms.hms_backend.controller;

import com.hms.hms_backend.dto.AppointmentRequest;
import com.hms.hms_backend.model.Patient;
import com.hms.hms_backend.service.PatientService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/patient")
@RequiredArgsConstructor
@CrossOrigin
public class PatientController {

    private final PatientService patientService;

    /**
     * ✔ GET Patient Profile
     */
    @GetMapping("/profile/{userId}")
    public ResponseEntity<?> getProfile(@PathVariable Long userId) {
        return patientService.getPatientProfile(userId);
    }

    /**
     * ✔ UPDATE Patient Profile
     */
    @PutMapping("/profile/{userId}")
    public ResponseEntity<?> updateProfile(
            @PathVariable Long userId,
            @RequestBody Patient updated
    ) {
        return patientService.updatePatientProfile(userId, updated);
    }

    /**
     * ✔ GET All Doctors
     */
    @GetMapping("/doctors")
    public ResponseEntity<?> getDoctors() {
        return patientService.getAllDoctors();
    }

    /**
     * ✔ BOOK APPOINTMENT
     */
    @PostMapping("/appointment/book/{userId}")
    public ResponseEntity<?> bookAppointment(
            @PathVariable Long userId,
            @RequestBody AppointmentRequest request
    ) {
        return patientService.bookAppointment(userId, request);
    }

    /**
     * ✔ GET Patient Appointments
     */
    @GetMapping("/appointments/{userId}")
    public ResponseEntity<?> getAppointments(@PathVariable Long userId) {
        return patientService.getPatientAppointments(userId);
    }

    /**
     * ✔ GET Medical Records
     */
    @GetMapping("/medical-records/{userId}")
    public ResponseEntity<?> getMedicalRecords(@PathVariable Long userId) {
        return patientService.getPatientMedicalRecords(userId);
    }

    /**
     * ✔ GET Bills
     */
    @GetMapping("/bills/{userId}")
    public ResponseEntity<?> getBills(@PathVariable Long userId) {
        return patientService.getPatientBills(userId);
    }
}
