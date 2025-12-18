package com.hms.hms_backend.service;

import com.hms.hms_backend.dto.MedicalRecordRequest;
import org.springframework.http.ResponseEntity;

public interface DoctorService {

    ResponseEntity<?> getDoctorAppointments(Long doctorUserId);

    ResponseEntity<?> getDoctorProfile(Long doctorUserId);

    ResponseEntity<?> updateDoctorProfile(Long doctorUserId);

    ResponseEntity<?> addMedicalRecord(MedicalRecordRequest request);

    ResponseEntity<?> getPatientHistory(Long patientUserId);

    ResponseEntity<?> acceptAppointment(Long appointmentId);

    ResponseEntity<?> rejectAppointment(Long appointmentId);

    ResponseEntity<?> completeAppointment(Long appointmentId);

    // ⭐ NEW: Search Medical Record using Appointment ID
    ResponseEntity<?> searchRecordByAppointmentId(Long appointmentId);
}
