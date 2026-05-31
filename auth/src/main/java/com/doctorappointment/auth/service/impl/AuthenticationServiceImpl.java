package com.doctorappointment.auth.service.impl;

import com.doctorappointment.auth.dto.LoginRequest;
import com.doctorappointment.auth.dto.LoginResponse;
import com.doctorappointment.auth.dto.OTPRequest;
import com.doctorappointment.auth.dto.OTPVerificationRequest;
import com.doctorappointment.auth.model.User;
import com.doctorappointment.auth.model.UserRole;
import com.doctorappointment.auth.repository.UserRepository;
import com.doctorappointment.auth.service.AuthenticationService;
import com.doctorappointment.auth.util.JWTUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Random;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class AuthenticationServiceImpl implements AuthenticationService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JWTUtils jwtUtils;

    @Value("${otp.expiration.minutes:5}")
    private int otpExpirationMinutes;

    // In-memory storage for OTP (in a real app, this should be a database table)
    private final ConcurrentHashMap<String, String> otpStore = new ConcurrentHashMap<>();
    private final ConcurrentHashMap<String, Long> otpTimestampStore = new ConcurrentHashMap<>();

    @Override
    public LoginResponse authenticate(LoginRequest loginRequest) {
        User user = userRepository.findByUsernameOrEmail(loginRequest.getUsername(), loginRequest.getUsername())
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (!passwordEncoder.matches(loginRequest.getPassword(), user.getPassword())) {
            throw new RuntimeException("Invalid credentials");
        }

        String token = jwtUtils.generateToken(user.getId(), user.getUsername(), user.getRole().name());

        return new LoginResponse(token, user.getId(), user.getUsername(), user.getEmail(), user.getRole());
    }

    @Override
    public String generateOTP(OTPRequest otpRequest) {
        String email = otpRequest.getEmail();
        
        // In a real application, you would send this to the user's email
        // For now, we'll generate a random 6-digit code
        Random random = new Random();
        int otp = 100000 + random.nextInt(900000); // Generate 6-digit OTP
        
        String otpString = String.valueOf(otp);
        otpStore.put(email, otpString);
        otpTimestampStore.put(email, System.currentTimeMillis());
        
        return otpString;
    }

    @Override
    public boolean verifyOTP(OTPVerificationRequest otpVerificationRequest) {
        String email = otpVerificationRequest.getEmail();
        String providedOtp = otpVerificationRequest.getOtp();
        
        String storedOtp = otpStore.get(email);
        Long timestamp = otpTimestampStore.get(email);
        
        if (storedOtp == null || timestamp == null) {
            return false;
        }
        
        // Check if OTP is expired (5 minutes)
        long currentTime = System.currentTimeMillis();
        if (currentTime - timestamp > (otpExpirationMinutes * 60 * 1000)) {
            // OTP expired, remove it
            otpStore.remove(email);
            otpTimestampStore.remove(email);
            return false;
        }
        
        // Verify OTP
        boolean isValid = storedOtp.equals(providedOtp);
        
        if (isValid) {
            // OTP valid, remove it from store
            otpStore.remove(email);
            otpTimestampStore.remove(email);
        }
        
        return isValid;
    }

    @Override
    public String generateJWT(Long userId, String username, String role) {
        return jwtUtils.generateToken(userId, username, role);
    }

    @Override
    public boolean validateJWT(String token) {
        return jwtUtils.validateToken(token);
    }
}