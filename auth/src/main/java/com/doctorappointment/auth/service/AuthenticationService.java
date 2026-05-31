package com.doctorappointment.auth.service;

import com.doctorappointment.auth.dto.LoginRequest;
import com.doctorappointment.auth.dto.LoginResponse;
import com.doctorappointment.auth.dto.OTPRequest;
import com.doctorappointment.auth.dto.OTPVerificationRequest;

public interface AuthenticationService {
    LoginResponse authenticate(LoginRequest loginRequest);
    String generateOTP(OTPRequest otpRequest);
    boolean verifyOTP(OTPVerificationRequest otpVerificationRequest);
    String generateJWT(Long userId, String username, String role);
    boolean validateJWT(String token);
}