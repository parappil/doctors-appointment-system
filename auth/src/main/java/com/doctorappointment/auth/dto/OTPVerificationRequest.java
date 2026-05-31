package com.doctorappointment.auth.dto;

import jakarta.validation.constraints.NotBlank;

public class OTPVerificationRequest {
    @NotBlank
    private String email;

    @NotBlank
    private String otp;

    public OTPVerificationRequest() {}

    public OTPVerificationRequest(String email, String otp) {
        this.email = email;
        this.otp = otp;
    }

    // Getters and Setters
    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getOtp() {
        return otp;
    }

    public void setOtp(String otp) {
        this.otp = otp;
    }
}