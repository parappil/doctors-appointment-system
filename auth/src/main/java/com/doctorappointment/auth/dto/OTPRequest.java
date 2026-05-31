package com.doctorappointment.auth.dto;

import jakarta.validation.constraints.NotBlank;

public class OTPRequest {
    @NotBlank
    private String email;

    public OTPRequest() {}

    public OTPRequest(String email) {
        this.email = email;
    }

    // Getters and Setters
    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}