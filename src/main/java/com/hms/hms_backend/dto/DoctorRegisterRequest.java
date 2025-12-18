package com.hms.hms_backend.dto;

import lombok.Data;

@Data
public class DoctorRegisterRequest {
    private String fullName;
    private String email;
    private String password;
    private String specialization;
    private Integer experience;
    private String phone;
}
