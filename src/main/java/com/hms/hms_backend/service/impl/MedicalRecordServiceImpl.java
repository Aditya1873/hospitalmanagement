package com.hms.hms_backend.service.impl;

import com.hms.hms_backend.dto.MedicalRecordRequest;
import com.hms.hms_backend.model.Appointment;
import com.hms.hms_backend.model.Doctor;
import com.hms.hms_backend.model.MedicalRecord;
import com.hms.hms_backend.model.Patient;
import com.hms.hms_backend.repository.AppointmentRepository;
import com.hms.hms_backend.repository.DoctorRepository;
import com.hms.hms_backend.repository.MedicalRecordRepository;
import com.hms.hms_backend.repository.PatientRepository;
import com.hms.hms_backend.service.MedicalRecordService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class MedicalRecordServiceImpl implements MedicalRecordService {

    private final MedicalRecordRepository medicalRecordRepository;
    private final AppointmentRepository appointmentRepository;
    private final PatientRepository patientRepository;
    private final DoctorRepository doctorRepository;

    /**
     * ADD MEDICAL RECORD (Doctor Only)
     */
    @Override
    public ResponseEntity<?> addMedicalRecord(MedicalRecordRequest request) {

        // ---- FIX 1: Appointment ID must not be null ----
        if (request.getAppointmentId() == null) {
            return ResponseEntity.badRequest().body("AppointmentId cannot be null");
        }

        Appointment appt = appointmentRepository.findById(request.getAppointmentId())
                .orElseThrow(() -> new RuntimeException("Appointment not found"));

        // ---- FIX 2: USE doctor & patient from appointment ----
        Doctor doctor = appt.getDoctor();
        Patient patient = appt.getPatient();

        if (doctor == null || doctor.getId() == null) {
            return ResponseEntity.badRequest().body("Doctor information missing in appointment");
        }

        if (patient == null || patient.getId() == null) {
            return ResponseEntity.badRequest().body("Patient information missing in appointment");
        }

        // ---- FIX 3: Security check ----
        if (!appt.getDoctor().getId().equals(doctor.getId())) {
            return ResponseEntity.status(403).body("This doctor is not assigned to this appointment");
        }

        // ---- FIX 4: Save record ----
        MedicalRecord record = MedicalRecord.builder()
                .appointment(appt)
                .doctor(doctor)
                .patient(patient)
                .diagnosis(request.getDiagnosis())
                .treatment(request.getTreatment())
                .prescription(request.getPrescription())
                .tests(request.getTests())
                .notes(request.getNotes())
                .build();

        medicalRecordRepository.save(record);

        return ResponseEntity.ok("Medical record added successfully");
    }

    /**
     * PATIENT → VIEW OWN MEDICAL RECORDS
     */
    @Override
    public ResponseEntity<?> getPatientMedicalRecords(Long patientUserId) {

        Patient patient = patientRepository.findByUserId(patientUserId)
                .orElseThrow(() -> new RuntimeException("Patient not found"));

        return ResponseEntity.ok(
                medicalRecordRepository.findByPatientId(patient.getId())
        );
    }


    /**
     * DOCTOR → VIEW PATIENT HISTORY
     */
    @Override
    public ResponseEntity<?> getDoctorPatientHistory(Long doctorUserId, Long patientId) {

        doctorRepository.findByUserId(doctorUserId)
                .orElseThrow(() -> new RuntimeException("Doctor not found"));

        return ResponseEntity.ok(
                medicalRecordRepository.findByPatientId(patientId)
        );
    }


    /**
     * ADMIN → VIEW ALL RECORDS
     */
    @Override
    public ResponseEntity<?> adminGetAllMedicalRecords() {
        return ResponseEntity.ok(medicalRecordRepository.findAll());
    }
}
