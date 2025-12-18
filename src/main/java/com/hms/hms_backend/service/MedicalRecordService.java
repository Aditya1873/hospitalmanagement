package com.hms.hms_backend.service;

import com.hms.hms_backend.dto.MedicalRecordRequest;
import org.springframework.http.ResponseEntity;

public interface MedicalRecordService {

    ResponseEntity<?> addMedicalRecord(MedicalRecordRequest request);

    ResponseEntity<?> getPatientMedicalRecords(Long patientUserId);

    ResponseEntity<?> getDoctorPatientHistory(Long doctorUserId, Long patientId);

    ResponseEntity<?> adminGetAllMedicalRecords();
}
