package com.doctorappointment.auth.controller;

import com.doctorappointment.auth.dto.*;
import com.doctorappointment.auth.service.AuthenticationService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@CrossOrigin(origins = "*", maxAge = 3600)
public class AuthController {

    @Autowired
    private AuthenticationService authenticationService;

    @PostMapping("/signin")
    public ResponseEntity<LoginResponse> authenticateUser(@Valid @RequestBody LoginRequest loginRequest) {
        LoginResponse response = authenticationService.authenticate(loginRequest);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/otp")
    public ResponseEntity<String> generateOTP(@Valid @RequestBody OTPRequest otpRequest) {
        String otp = authenticationService.generateOTP(otpRequest);
        return ResponseEntity.ok(otp);
    }

    @PostMapping("/verify-otp")
    public ResponseEntity<Boolean> verifyOTP(@Valid @RequestBody OTPVerificationRequest otpVerificationRequest) {
        boolean isValid = authenticationService.verifyOTP(otpVerificationRequest);
        return ResponseEntity.ok(isValid);
    }

    @PostMapping("/signup")
    public ResponseEntity<String> registerUser(@Valid @RequestBody SignupRequest signupRequest) {
        // For demonstration purposes, we would create the user here
        // In a real app, this would be implemented with proper validation and user creation
        return ResponseEntity.ok("User registered successfully");
    }
}