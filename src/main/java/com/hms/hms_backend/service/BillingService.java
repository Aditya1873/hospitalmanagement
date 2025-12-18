package com.hms.hms_backend.service;

import org.springframework.http.ResponseEntity;

public interface BillingService {

    ResponseEntity<?> generateBillForAppointment(Long appointmentId);

    ResponseEntity<?> getBillsForPatient(Long patientUserId);

    ResponseEntity<?> adminGetAllBills();

    ResponseEntity<?> updateBillStatus(Long billId, String status);
}
