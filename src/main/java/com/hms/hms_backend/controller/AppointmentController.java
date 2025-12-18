package com.hms.hms_backend.controller;

import com.hms.hms_backend.dto.AppointmentRequest;
import com.hms.hms_backend.service.AppointmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/appointment")
@RequiredArgsConstructor
@CrossOrigin
public class AppointmentController {

    private final AppointmentService appointmentService;

    @PostMapping("/book/{patientUserId}")
    public ResponseEntity<?> book(@RequestBody AppointmentRequest request, @PathVariable Long patientUserId) {
        return appointmentService.bookAppointment(request, patientUserId);
    }

    @GetMapping("/patient/{patientUserId}")
    public ResponseEntity<?> getForPatient(@PathVariable Long patientUserId) {
        return appointmentService.getAppointmentsForPatient(patientUserId);
    }

    @GetMapping("/doctor/{doctorUserId}")
    public ResponseEntity<?> getForDoctor(@PathVariable Long doctorUserId) {
        return appointmentService.getAppointmentsForDoctor(doctorUserId);
    }

    @GetMapping("/admin/all")
    public ResponseEntity<?> getAll() {
        return appointmentService.adminGetAllAppointments();
    }

    @PatchMapping("/{appointmentId}/accept/{doctorUserId}")
    public ResponseEntity<?> accept(@PathVariable Long appointmentId, @PathVariable Long doctorUserId) {
        return appointmentService.acceptAppointment(appointmentId, doctorUserId);
    }

    @PatchMapping("/{appointmentId}/reject/{doctorUserId}")
    public ResponseEntity<?> reject(@PathVariable Long appointmentId, @PathVariable Long doctorUserId) {
        return appointmentService.rejectAppointment(appointmentId, doctorUserId);
    }

    @PatchMapping("/{appointmentId}/complete/{doctorUserId}")
    public ResponseEntity<?> complete(@PathVariable Long appointmentId, @PathVariable Long doctorUserId) {
        return appointmentService.completeAppointment(appointmentId, doctorUserId);
    }
}
