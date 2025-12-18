package com.hms.hms_backend.controller;

import com.hms.hms_backend.service.BillingService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/billing")
@RequiredArgsConstructor
@CrossOrigin
public class BillingController {

    private final BillingService billingService;

    @PostMapping("/generate/{appointmentId}")
    public ResponseEntity<?> generateBill(@PathVariable Long appointmentId) {
        return billingService.generateBillForAppointment(appointmentId);
    }

    @GetMapping("/patient/{patientUserId}")
    public ResponseEntity<?> getBillsForPatient(@PathVariable Long patientUserId) {
        return billingService.getBillsForPatient(patientUserId);
    }

    @GetMapping("/admin/all")
    public ResponseEntity<?> getAllBills() {
        return billingService.adminGetAllBills();
    }

    @PatchMapping("/{billId}/status/{status}")
    public ResponseEntity<?> updateBill(@PathVariable Long billId, @PathVariable String status) {
        return billingService.updateBillStatus(billId, status);
    }
}
