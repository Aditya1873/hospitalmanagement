package com.hms.hms_backend.dto;

import lombok.Data;

@Data
public class BillRequest {
    private Long appointmentId;
    private Double consultationFee;
    private Double testCharges;
}
