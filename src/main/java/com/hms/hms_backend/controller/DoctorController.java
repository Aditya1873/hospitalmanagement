package com.hms.hms_backend.controller;

import com.hms.hms_backend.dto.MedicalRecordRequest;
import com.hms.hms_backend.service.DoctorService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/doctor")
@RequiredArgsConstructor
@CrossOrigin
public class DoctorController {

    private final DoctorService doctorService;

    @GetMapping("/appointments/{doctorUserId}")
    public ResponseEntity<?> getAppointments(@PathVariable Long doctorUserId) {
        return doctorService.getDoctorAppointments(doctorUserId);
    }

    @GetMapping("/profile/{doctorUserId}")
    public ResponseEntity<?> getProfile(@PathVariable Long doctorUserId) {
        return doctorService.getDoctorProfile(doctorUserId);
    }

    @PutMapping("/profile/{doctorUserId}")
    public ResponseEntity<?> updateDoctorProfile(@PathVariable Long doctorUserId) {
        return doctorService.updateDoctorProfile(doctorUserId);
    }

    @PostMapping("/medical-record")
    public ResponseEntity<?> addRecord(@RequestBody MedicalRecordRequest req) {
        return doctorService.addMedicalRecord(req);
    }

    @GetMapping("/patient/{patientUserId}/history")
    public ResponseEntity<?> getHistory(@PathVariable Long patientUserId) {
        return doctorService.getPatientHistory(patientUserId);
    }

    @PutMapping("/appointment/{appointmentId}/accept")
    public ResponseEntity<?> accept(@PathVariable Long appointmentId) {
        return doctorService.acceptAppointment(appointmentId);
    }

    @PutMapping("/appointment/{appointmentId}/reject")
    public ResponseEntity<?> reject(@PathVariable Long appointmentId) {
        return doctorService.rejectAppointment(appointmentId);
    }

    @PutMapping("/appointment/{appointmentId}/complete")
    public ResponseEntity<?> complete(@PathVariable Long appointmentId) {
        return doctorService.completeAppointment(appointmentId);
    }

    // ⭐ NEW → Search medical record by appointmentId
    @GetMapping("/medical-record/search/{appointmentId}")
    public ResponseEntity<?> searchRecord(@PathVariable Long appointmentId) {
        return doctorService.searchRecordByAppointmentId(appointmentId);
    }
}
