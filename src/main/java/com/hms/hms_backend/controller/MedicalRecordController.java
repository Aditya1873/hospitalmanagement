package com.hms.hms_backend.controller;

import com.hms.hms_backend.dto.MedicalRecordRequest;
import com.hms.hms_backend.service.MedicalRecordService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/medical-record")
@RequiredArgsConstructor
@CrossOrigin
public class MedicalRecordController {

    private final MedicalRecordService medicalRecordService;

    @PostMapping("/add")
    public ResponseEntity<?> addRecord(@RequestBody MedicalRecordRequest request) {
        return medicalRecordService.addMedicalRecord(request);
    }

    @GetMapping("/patient/{patientUserId}")
    public ResponseEntity<?> getPatientRecords(@PathVariable Long patientUserId) {
        return medicalRecordService.getPatientMedicalRecords(patientUserId);
    }

    @GetMapping("/doctor/{doctorUserId}/{patientId}")
    public ResponseEntity<?> getDoctorPatientHistory(
            @PathVariable Long doctorUserId,
            @PathVariable Long patientId
    ) {
        return medicalRecordService.getDoctorPatientHistory(doctorUserId, patientId);
    }

    @GetMapping("/admin/all")
    public ResponseEntity<?> getAllRecords() {
        return medicalRecordService.adminGetAllMedicalRecords();
    }
}
