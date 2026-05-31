package com.doctorappointment.notification.service.impl;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.mail.javamail.JavaMailSender;

import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class EmailServiceTest {
    
    @Mock
    private JavaMailSender mailSender;
    
    @InjectMocks
    private EmailService emailService;
    
    @Test
    public void testSendEmail_Success() throws MessagingException {
        // Mock the mail sender
        MimeMessage mimeMessage = mock(MimeMessage.class);
        when(mailSender.createMimeMessage()).thenReturn(mimeMessage);
        
        // Execute
        emailService.sendEmail("test@example.com", "Test Subject", "Test Content");
        
        // Verify
        verify(mailSender, times(1)).send(mimeMessage);
    }
    
    @Test
    public void testSendEmail_ThrowsException() throws MessagingException {
        // Mock the mail sender to throw an exception
        MimeMessage mimeMessage = mock(MimeMessage.class);
        when(mailSender.createMimeMessage()).thenReturn(mimeMessage);
        doThrow(new org.springframework.mail.MailSendException("Test exception")).when(mailSender).send(mimeMessage);
        
        // Assert that MailException is thrown
        org.junit.jupiter.api.Assertions.assertThrows(
                org.springframework.mail.MailException.class,
                () -> emailService.sendEmail("test@example.com", "Test Subject", "Test Content")
        );
        
        // Verify
        verify(mailSender, times(1)).send(mimeMessage);
    }
}