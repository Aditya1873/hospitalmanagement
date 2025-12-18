package com.hms.hms_backend.dto;

import lombok.Data;

@Data
public class MedicalRecordRequest {
    private Long appointmentId;

    private String diagnosis;
    private String treatment;
    private String prescription;
    private String tests;
    private String notes;
}


