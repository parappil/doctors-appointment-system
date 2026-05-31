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
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class AuthenticationServiceImplTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @Mock
    private JWTUtils jwtUtils;

    @InjectMocks
    private AuthenticationServiceImpl authenticationService;

    private User testUser;

    @BeforeEach
    void setUp() {
        testUser = new User("testuser", "test@example.com", "password", UserRole.PATIENT);
        testUser.setId(1L);
    }

    @Test
    void authenticate_ValidCredentials_ReturnsLoginResponse() {
        // Arrange
        LoginRequest loginRequest = new LoginRequest("testuser", "password");
        when(userRepository.findByUsernameOrEmail("testuser", "testuser"))
                .thenReturn(Optional.of(testUser));
        when(passwordEncoder.matches("password", "password")).thenReturn(true);
        when(jwtUtils.generateToken(1L, "testuser", "PATIENT")).thenReturn("test-jwt-token");

        // Act
        LoginResponse response = authenticationService.authenticate(loginRequest);

        // Assert
        assertNotNull(response);
        assertEquals("test-jwt-token", response.getToken());
        assertEquals(1L, response.getId());
        assertEquals("testuser", response.getUsername());
        assertEquals("test@example.com", response.getEmail());
        assertEquals(UserRole.PATIENT, response.getRole());
    }

    @Test
    void authenticate_InvalidCredentials_ThrowsException() {
        // Arrange
        LoginRequest loginRequest = new LoginRequest("testuser", "wrongpassword");
        when(userRepository.findByUsernameOrEmail("testuser", "testuser"))
                .thenReturn(Optional.of(testUser));
        when(passwordEncoder.matches("wrongpassword", "password")).thenReturn(false);

        // Act & Assert
        assertThrows(RuntimeException.class, () -> authenticationService.authenticate(loginRequest));
    }

    @Test
    void generateOTP_CreatesValidOTP() {
        // Arrange
        OTPRequest otpRequest = new OTPRequest("test@example.com");

        // Act
        String otp = authenticationService.generateOTP(otpRequest);

        // Assert
        assertNotNull(otp);
        assertEquals(6, otp.length());
        assertTrue(otp.matches("\\d{6}"));
    }

    @Test
    void verifyOTP_ValidOTP_ReturnsTrue() {
        // Arrange
        OTPRequest otpRequest = new OTPRequest("test@example.com");
        String otp = authenticationService.generateOTP(otpRequest);
        OTPVerificationRequest otpVerificationRequest = new OTPVerificationRequest("test@example.com", otp);

        // Act
        boolean isValid = authenticationService.verifyOTP(otpVerificationRequest);

        // Assert
        assertTrue(isValid);
    }

    @Test
    void verifyOTP_InvalidOTP_ReturnsFalse() {
        // Arrange
        OTPVerificationRequest otpVerificationRequest = new OTPVerificationRequest("test@example.com", "123456");

        // Act
        boolean isValid = authenticationService.verifyOTP(otpVerificationRequest);

        // Assert
        assertFalse(isValid);
    }
}