package com.hms.hms_backend.service;

import com.hms.hms_backend.dto.AppointmentRequest;
import org.springframework.http.ResponseEntity;

public interface AppointmentService {

    ResponseEntity<?> bookAppointment(AppointmentRequest request, Long patientUserId);

    ResponseEntity<?> getAppointmentsForPatient(Long patientUserId);

    ResponseEntity<?> getAppointmentsForDoctor(Long doctorUserId);

    ResponseEntity<?> adminGetAllAppointments();

    ResponseEntity<?> acceptAppointment(Long appointmentId, Long doctorUserId);

    ResponseEntity<?> rejectAppointment(Long appointmentId, Long doctorUserId);

    ResponseEntity<?> completeAppointment(Long appointmentId, Long doctorUserId);
}
