package com.hms.hms_backend.service.impl;

import com.hms.hms_backend.model.Appointment;
import com.hms.hms_backend.model.Bill;
import com.hms.hms_backend.model.Patient;
import com.hms.hms_backend.repository.AppointmentRepository;
import com.hms.hms_backend.repository.BillRepository;
import com.hms.hms_backend.repository.PatientRepository;
import com.hms.hms_backend.service.BillingService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class BillingServiceImpl implements BillingService {

    private final BillRepository billRepository;
    private final AppointmentRepository appointmentRepository;
    private final PatientRepository patientRepository;

    @Override
    public ResponseEntity<?> generateBillForAppointment(Long appointmentId) {

        Appointment appt = appointmentRepository.findById(appointmentId)
                .orElseThrow(() -> new RuntimeException("Appointment not found"));

        Bill bill = Bill.builder()
                .appointment(appt)
                .patient(appt.getPatient())
                .consultationFee(500.0)
                .testCharges(0.0)
                .status(Bill.BillStatus.UNPAID)
                .build();

        billRepository.save(bill);

        return ResponseEntity.ok("Bill generated successfully");
    }

    @Override
    public ResponseEntity<?> getBillsForPatient(Long patientUserId) {

        Patient patient = patientRepository.findByUserId(patientUserId)
                .orElseThrow(() -> new RuntimeException("Patient not found"));

        return ResponseEntity.ok(
                billRepository.findByPatientId(patient.getId())  // FIXED
        );
    }

    @Override
    public ResponseEntity<?> adminGetAllBills() {
        return ResponseEntity.ok(billRepository.findAll());
    }

    @Override
    public ResponseEntity<?> updateBillStatus(Long billId, String status) {

        Bill bill = billRepository.findById(billId)
                .orElseThrow(() -> new RuntimeException("Bill not found"));

        bill.setStatus(Bill.BillStatus.valueOf(status.toUpperCase()));

        billRepository.save(bill);

        return ResponseEntity.ok("Bill status updated!");
    }
}
