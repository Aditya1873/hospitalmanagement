package com.hms.hms_backend.service.impl;

import com.hms.hms_backend.dto.MedicalRecordRequest;
import com.hms.hms_backend.model.Appointment;
import com.hms.hms_backend.model.Doctor;
import com.hms.hms_backend.model.MedicalRecord;
import com.hms.hms_backend.model.Patient;
import com.hms.hms_backend.repository.*;
import com.hms.hms_backend.service.DoctorService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class DoctorServiceImpl implements DoctorService {

    private final AppointmentRepository appointmentRepository;
    private final DoctorRepository doctorRepository;
    private final PatientRepository patientRepository;
    private final MedicalRecordRepository medicalRecordRepository;

    /**
     * Get all appointments for doctor
     */
    @Override
    public ResponseEntity<?> getDoctorAppointments(Long doctorUserId) {

        Doctor doctor = doctorRepository.findByUserId(doctorUserId)
                .orElseThrow(() -> new RuntimeException("Doctor not found"));

        return ResponseEntity.ok(
                appointmentRepository.findByDoctorId(doctor.getId())
        );
    }

    /**
     * Get doctor profile
     */
    @Override
    public ResponseEntity<?> getDoctorProfile(Long doctorUserId) {

        Doctor doctor = doctorRepository.findByUserId(doctorUserId)
                .orElseThrow(() -> new RuntimeException("Doctor not found"));

        return ResponseEntity.ok(doctor);
    }

    /**
     * Toggle availability
     */
    @Override
    public ResponseEntity<?> updateDoctorProfile(Long doctorUserId) {

        Doctor doctor = doctorRepository.findByUserId(doctorUserId)
                .orElseThrow(() -> new RuntimeException("Doctor not found"));

        doctor.setAvailable(!doctor.isAvailable());
        doctorRepository.save(doctor);

        return ResponseEntity.ok("Doctor availability updated!");
    }

    /**
     * Add Medical Record
     */
    @Override
    public ResponseEntity<?> addMedicalRecord(MedicalRecordRequest req) {

        if (req.getAppointmentId() == null) {
            return ResponseEntity.badRequest().body("Appointment ID cannot be null");
        }

        // Fetch appointment
        Appointment appt = appointmentRepository.findById(req.getAppointmentId())
                .orElseThrow(() -> new RuntimeException("Appointment not found"));

        // Extract doctor & patient from appointment
        Doctor doctor = appt.getDoctor();
        Patient patient = appt.getPatient();

        if (doctor == null || doctor.getId() == null) {
            return ResponseEntity.badRequest().body("Doctor not linked to appointment");
        }

        if (patient == null || patient.getId() == null) {
            return ResponseEntity.badRequest().body("Patient not linked to appointment");
        }

        // Security check — only assigned doctor can add record
        if (!appt.getDoctor().getId().equals(doctor.getId())) {
            return ResponseEntity.status(403).body("This doctor is not assigned to this appointment");
        }

        // Build medical record
        MedicalRecord record = MedicalRecord.builder()
                .appointment(appt)
                .doctor(doctor)
                .patient(patient)
                .diagnosis(req.getDiagnosis())
                .treatment(req.getTreatment())
                .prescription(req.getPrescription())
                .tests(req.getTests())
                .notes(req.getNotes())
                .build();

        medicalRecordRepository.save(record);

        return ResponseEntity.ok("Medical record added successfully");
    }

    /**
     * Get Patient History
     */
    @Override
    public ResponseEntity<?> getPatientHistory(Long patientUserId) {

        Patient patient = patientRepository.findByUserId(patientUserId)
                .orElseThrow(() -> new RuntimeException("Patient not found"));

        return ResponseEntity.ok(
                medicalRecordRepository.findByPatientId(patient.getId())
        );
    }

    /**
     * Accept Appointment
     */
    @Override
    public ResponseEntity<?> acceptAppointment(Long appointmentId) {

        Appointment appt = appointmentRepository.findById(appointmentId)
                .orElseThrow(() -> new RuntimeException("Appointment not found"));

        appt.setStatus(Appointment.Status.CONFIRMED);
        appointmentRepository.save(appt);

        return ResponseEntity.ok("Appointment accepted");
    }

    /**
     * Reject Appointment
     */
    @Override
    public ResponseEntity<?> rejectAppointment(Long appointmentId) {

        Appointment appt = appointmentRepository.findById(appointmentId)
                .orElseThrow(() -> new RuntimeException("Appointment not found"));

        appt.setStatus(Appointment.Status.REJECTED);
        appointmentRepository.save(appt);

        return ResponseEntity.ok("Appointment rejected");
    }

    /**
     * Complete Appointment
     */
    @Override
    public ResponseEntity<?> completeAppointment(Long appointmentId) {

        Appointment appt = appointmentRepository.findById(appointmentId)
                .orElseThrow(() -> new RuntimeException("Appointment not found"));

        appt.setStatus(Appointment.Status.COMPLETED);
        appointmentRepository.save(appt);

        return ResponseEntity.ok("Appointment completed");
    }
    @Override
    public ResponseEntity<?> searchRecordByAppointmentId(Long appointmentId) {

        if (appointmentId == null) {
            return ResponseEntity.badRequest().body("Appointment ID cannot be null");
        }

        // Fetch records linked to this appointment
        var records = medicalRecordRepository.findByAppointmentId(appointmentId);

        if (records.isEmpty()) {
            return ResponseEntity.status(404)
                    .body("No medical record found for Appointment ID: " + appointmentId);
        }

        return ResponseEntity.ok(records);
    }

}
