package com.hms.hms_backend.service;

import com.hms.hms_backend.dto.AppointmentRequest;
import com.hms.hms_backend.model.Patient;
import org.springframework.http.ResponseEntity;

public interface PatientService {

    ResponseEntity<?> getPatientProfile(Long userId);

    ResponseEntity<?> updatePatientProfile(Long userId, Patient updated);

    ResponseEntity<?> getAllDoctors();

    ResponseEntity<?> bookAppointment(Long userId, AppointmentRequest request);

    ResponseEntity<?> getPatientAppointments(Long userId);

    ResponseEntity<?> getPatientMedicalRecords(Long userId);

    ResponseEntity<?> getPatientBills(Long userId);
}
