package com.hms.hms_backend.repository;

import com.hms.hms_backend.model.Bill;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BillRepository extends JpaRepository<Bill, Long> {

    // All bills of a patient
    List<Bill> findByPatientId(Long patientId);
}
