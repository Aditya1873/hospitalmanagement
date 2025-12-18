package com.hms.hms_backend.service.impl;

import com.hms.hms_backend.dto.AppointmentRequest;
import com.hms.hms_backend.model.Appointment;
import com.hms.hms_backend.model.Doctor;
import com.hms.hms_backend.model.Patient;
import com.hms.hms_backend.repository.AppointmentRepository;
import com.hms.hms_backend.repository.DoctorRepository;
import com.hms.hms_backend.repository.PatientRepository;
import com.hms.hms_backend.service.AppointmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AppointmentServiceImpl implements AppointmentService {

    private final AppointmentRepository appointmentRepository;
    private final PatientRepository patientRepository;
    private final DoctorRepository doctorRepository;

    @Override
    public ResponseEntity<?> bookAppointment(AppointmentRequest request, Long patientUserId) {

        Patient patient = patientRepository.findByUserId(patientUserId)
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

        return ResponseEntity.ok("Appointment booked successfully");
    }

    @Override
    public ResponseEntity<?> getAppointmentsForPatient(Long patientUserId) {
        Patient patient = patientRepository.findByUserId(patientUserId)
                .orElseThrow(() -> new RuntimeException("Patient not found"));

        List<Appointment> list = appointmentRepository.findByPatientId(patient.getId());
        return ResponseEntity.ok(list);
    }

    @Override
    public ResponseEntity<?> getAppointmentsForDoctor(Long doctorUserId) {
        Doctor doctor = doctorRepository.findByUserId(doctorUserId)
                .orElseThrow(() -> new RuntimeException("Doctor not found"));

        List<Appointment> list = appointmentRepository.findByDoctorId(doctor.getId());
        return ResponseEntity.ok(list);
    }

    @Override
    public ResponseEntity<?> adminGetAllAppointments() {
        return ResponseEntity.ok(appointmentRepository.findAll());
    }

    @Override
    public ResponseEntity<?> acceptAppointment(Long appointmentId, Long doctorUserId) {

        Appointment appt = appointmentRepository.findById(appointmentId)
                .orElseThrow(() -> new RuntimeException("Appointment not found"));

        if (!appt.getDoctor().getUser().getId().equals(doctorUserId)) {
            return ResponseEntity.status(403).body("Not your appointment");
        }

        appt.setStatus(Appointment.Status.CONFIRMED);
        appointmentRepository.save(appt);

        return ResponseEntity.ok("Appointment accepted");
    }

    @Override
    public ResponseEntity<?> rejectAppointment(Long appointmentId, Long doctorUserId) {

        Appointment appt = appointmentRepository.findById(appointmentId)
                .orElseThrow(() -> new RuntimeException("Appointment not found"));

        if (!appt.getDoctor().getUser().getId().equals(doctorUserId)) {
            return ResponseEntity.status(403).body("Not your appointment");
        }

        appt.setStatus(Appointment.Status.REJECTED);
        appointmentRepository.save(appt);

        return ResponseEntity.ok("Appointment rejected");
    }

    @Override
    public ResponseEntity<?> completeAppointment(Long appointmentId, Long doctorUserId) {

        Appointment appt = appointmentRepository.findById(appointmentId)
                .orElseThrow(() -> new RuntimeException("Appointment not found"));

        if (!appt.getDoctor().getUser().getId().equals(doctorUserId)) {
            return ResponseEntity.status(403).body("Not your appointment");
        }

        appt.setStatus(Appointment.Status.COMPLETED);
        appointmentRepository.save(appt);

        return ResponseEntity.ok("Appointment completed");
    }
}
