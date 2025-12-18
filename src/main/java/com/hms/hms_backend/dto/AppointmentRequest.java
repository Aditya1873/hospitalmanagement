package com.hms.hms_backend.dto;

import lombok.Data;

@Data
public class AppointmentRequest {
    private Long doctorId;
    private String date;
    private String timeSlot;
}
