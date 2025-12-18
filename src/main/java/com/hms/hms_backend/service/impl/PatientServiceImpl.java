package com.hms.hms_backend.service.impl;

import com.hms.hms_backend.dto.AppointmentRequest;
import com.hms.hms_backend.model.Appointment;
import com.hms.hms_backend.model.Doctor;
import com.hms.hms_backend.model.Patient;
import com.hms.hms_backend.model.User;
import com.hms.hms_backend.repository.*;
import com.hms.hms_backend.service.PatientService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
@RequiredArgsConstructor
public class PatientServiceImpl implements PatientService {

    private final UserRepository userRepository;
    private final PatientRepository patientRepository;
    private final DoctorRepository doctorRepository;
    private final AppointmentRepository appointmentRepository;
    private final MedicalRecordRepository medicalRecordRepository;
    private final BillRepository billRepository;

    /**
     * 1. Get logged-in patient profile
     */
    @Override
    public ResponseEntity<?> getPatientProfile(Long userId) {

        userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Patient patient = patientRepository.findByUserId(userId)
                .orElseThrow(() -> new RuntimeException("Patient profile not found"));

        return ResponseEntity.ok(patient);
    }

    /**
     * 2. Update patient profile
     */
    @Override
    public ResponseEntity<?> updatePatientProfile(Long userId, Patient updated) {

        userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Patient patient = patientRepository.findByUserId(userId)
                .orElseThrow(() -> new RuntimeException("Patient not found"));

        patient.setAge(updated.getAge());
        patient.setGender(updated.getGender());
        patient.setBloodGroup(updated.getBloodGroup());
        patient.setAddress(updated.getAddress());
        patient.setPhone(updated.getPhone());

        patientRepository.save(patient);

        return ResponseEntity.ok("Profile updated successfully!");
    }

    /**
     * 3. VIEW ALL DOCTORS
     */
    @Override
    public ResponseEntity<?> getAllDoctors() {
        return ResponseEntity.ok(doctorRepository.findAll());
    }

    /**
     * 4. BOOK APPOINTMENT
     */
    @Override
    public ResponseEntity<?> bookAppointment(Long userId, AppointmentRequest request) {

        Patient patient = patientRepository.findByUserId(userId)
                .orElseThrow(() -> new RuntimeException("Patient not found"));

        Doctor doctor = doctorRepository.findById(request.getDoctorId())
                .orElseThrow(() -> new RuntimeException("Doctor not found"));

        Appointment appt = Appointment.builder()
                .patient(patient)
                .doctor(doctor)
                .date(LocalDate.parse(request.getDate()))
                .timeSlot(request.getTimeSlot())
                .status(Appointment.Status.PENDING)
                .build();

        appointmentRepository.save(appt);

        return ResponseEntity.ok("Appointment booked successfully!");
    }

    /**
     * 5. Get patient appointments
     */
    @Override
    public ResponseEntity<?> getPatientAppointments(Long userId) {

        Patient patient = patientRepository.findByUserId(userId)
                .orElseThrow(() -> new RuntimeException("Patient not found"));

        return ResponseEntity.ok(appointmentRepository.findByPatientId(patient.getId()));
    }

    /**
     * 6. Get patient medical records
     */
    @Override
    public ResponseEntity<?> getPatientMedicalRecords(Long userId) {

        Patient patient = patientRepository.findByUserId(userId)
                .orElseThrow(() -> new RuntimeException("Patient not found"));

        return ResponseEntity.ok(medicalRecordRepository.findByPatientId(patient.getId()));
    }

    /**
     * 7. Get patient bills
     */
    @Override
    public ResponseEntity<?> getPatientBills(Long userId) {

        Patient patient = patientRepository.findByUserId(userId)
                .orElseThrow(() -> new RuntimeException("Patient not found"));

        return ResponseEntity.ok(billRepository.findByPatientId(patient.getId()));
    }
}
