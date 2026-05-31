package com.doctorappointment.notification.service.impl;

import com.doctorappointment.notification.entity.Notification;
import com.doctorappointment.notification.repository.NotificationRepository;
import com.doctorappointment.notification.service.impl.EmailService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.mail.javamail.JavaMailSender;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class NotificationServiceImplTest {
    
    @Mock
    private NotificationRepository notificationRepository;
    
    @Mock
    private EmailService emailService;
    
    @InjectMocks
    private NotificationServiceImpl notificationService;
    
    private Notification testNotification;
    private String testEmail = "test@example.com";
    private String testDetails = "Test appointment details";
    
    @BeforeEach
    void setUp() {
        testNotification = new Notification(testEmail, "APPOINTMENT_CONFIRMATION", "Test Subject", "Test Message");
    }
    
    @Test
    void testSendAppointmentConfirmation() throws Exception {
        // Mock the save operation
        when(notificationRepository.save(any(Notification.class))).thenReturn(testNotification);
        
        // Execute
        notificationService.sendAppointmentConfirmation(testEmail, testDetails);
        
        // Verify
        verify(notificationRepository, times(2)).save(any(Notification.class));
        verify(emailService, times(1)).sendEmail(anyString(), anyString(), anyString());
    }
    
    @Test
    void testSendAppointmentReminder() throws Exception {
        // Mock the save operation
        when(notificationRepository.save(any(Notification.class))).thenReturn(testNotification);
        
        // Execute
        notificationService.sendAppointmentReminder(testEmail, testDetails);
        
        // Verify
        verify(notificationRepository, times(2)).save(any(Notification.class));
        verify(emailService, times(1)).sendEmail(anyString(), anyString(), anyString());
    }
    
    @Test
    void testSendQueueTokenStatusChange() throws Exception {
        // Mock the save operation
        when(notificationRepository.save(any(Notification.class))).thenReturn(testNotification);
        
        // Execute
        notificationService.sendQueueTokenStatusChange(testEmail, testDetails, "IN_PROGRESS");
        
        // Verify
        verify(notificationRepository, times(2)).save(any(Notification.class));
        verify(emailService, times(1)).sendEmail(anyString(), anyString(), anyString());
    }
    
    @Test
    void testSendAiReportDelivery() throws Exception {
        // Mock the save operation
        when(notificationRepository.save(any(Notification.class))).thenReturn(testNotification);
        
        // Execute
        notificationService.sendAiReportDelivery(testEmail, testDetails);
        
        // Verify
        verify(notificationRepository, times(2)).save(any(Notification.class));
        verify(emailService, times(1)).sendEmail(anyString(), anyString(), anyString());
    }
    
    @Test
    void testSaveNotification() {
        // Mock the repository
        when(notificationRepository.save(testNotification)).thenReturn(testNotification);
        
        // Execute
        Notification result = notificationService.saveNotification(testNotification);
        
        // Verify
        assertEquals(testNotification, result);
        verify(notificationRepository, times(1)).save(testNotification);
    }
    
    @Test
    void testGetNotificationsByRecipient() {
        // Mock repository
        List<Notification> notifications = Arrays.asList(testNotification);
        when(notificationRepository.findByRecipientEmail(testEmail)).thenReturn(notifications);
        
        // Execute
        List<Notification> result = notificationService.getNotificationsByRecipient(testEmail);
        
        // Verify
        assertEquals(notifications, result);
        verify(notificationRepository, times(1)).findByRecipientEmail(testEmail);
    }
    
    @Test
    void testMarkAsSent() {
        // Mock repository
        when(notificationRepository.findById(1L)).thenReturn(java.util.Optional.of(testNotification));
        
        // Execute
        notificationService.markAsSent(1L);
        
        // Verify
        verify(notificationRepository, times(1)).findById(1L);
        verify(notificationRepository, times(1)).save(testNotification);
        assertTrue(testNotification.getSent());
    }
}