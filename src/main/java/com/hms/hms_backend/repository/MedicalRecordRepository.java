package com.hms.hms_backend.repository;

import com.hms.hms_backend.model.MedicalRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface MedicalRecordRepository extends JpaRepository<MedicalRecord, Long> {

    // ⭐ REQUIRED FOR SEARCH BY APPOINTMENT ID
    List<MedicalRecord> findByAppointmentId(Long appointmentId);

    // Already existing methods
    List<MedicalRecord> findByPatientId(Long patientId);
}
