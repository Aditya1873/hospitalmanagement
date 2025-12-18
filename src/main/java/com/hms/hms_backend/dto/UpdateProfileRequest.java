package com.hms.hms_backend.dto;

import lombok.Data;

@Data
public class UpdateProfileRequest {

    private Integer age;
    private String gender;
    private String bloodGroup;
    private String address;
    private String phone;
}
