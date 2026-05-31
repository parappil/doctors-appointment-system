package com.doctorappointment.notification.service.impl;

import com.doctorappointment.notification.entity.Notification;
import com.doctorappointment.notification.repository.NotificationRepository;
import com.doctorappointment.notification.service.NotificationService;
import com.doctorappointment.notification.service.impl.EmailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class NotificationServiceImpl implements NotificationService {
    
    @Autowired
    private NotificationRepository notificationRepository;
    
    @Autowired
    private EmailService emailService;
    
    @Override
    public void sendAppointmentConfirmation(String recipientEmail, String appointmentDetails) {
        String subject = "Appointment Confirmation";
        String message = "<h2>Appointment Confirmed</h2>" +
                "<p>Your appointment has been confirmed.</p>" +
                "<p><strong>Details:</strong></p>" +
                "<p>" + appointmentDetails + "</p>";
        
        // Create and save notification
        Notification notification = new Notification(recipientEmail, "APPOINTMENT_CONFIRMATION", subject, message);
        notification = notificationRepository.save(notification);
        
        try {
            // Send email
            emailService.sendEmail(recipientEmail, subject, message);
            // Mark as sent
            notification.setSent(true);
            notification.setSentAt(LocalDateTime.now());
            notificationRepository.save(notification);
        } catch (Exception e) {
            // Log error but don't stop the process
            System.err.println("Failed to send email: " + e.getMessage());
        }
    }
    
    @Override
    public void sendAppointmentReminder(String recipientEmail, String appointmentDetails) {
        String subject = "Appointment Reminder";
        String message = "<h2>Appointment Reminder</h2>" +
                "<p>This is a reminder for your upcoming appointment.</p>" +
                "<p><strong>Details:</strong></p>" +
                "<p>" + appointmentDetails + "</p>";
        
        // Create and save notification
        Notification notification = new Notification(recipientEmail, "APPOINTMENT_REMINDER", subject, message);
        notification = notificationRepository.save(notification);
        
        try {
            // Send email
            emailService.sendEmail(recipientEmail, subject, message);
            // Mark as sent
            notification.setSent(true);
            notification.setSentAt(LocalDateTime.now());
            notificationRepository.save(notification);
        } catch (Exception e) {
            // Log error but don't stop the process
            System.err.println("Failed to send email: " + e.getMessage());
        }
    }
    
    @Override
    public void sendQueueTokenStatusChange(String recipientEmail, String queueTokenDetails, String status) {
        String subject = "Queue Token Status Change";
        String message = "<h2>Queue Token Status Changed</h2>" +
                "<p>Your queue token status has been updated.</p>" +
                "<p><strong>Status:</strong> " + status + "</p>" +
                "<p><strong>Details:</strong></p>" +
                "<p>" + queueTokenDetails + "</p>";
        
        // Create and save notification
        Notification notification = new Notification(recipientEmail, "QUEUE_STATUS_CHANGE", subject, message);
        notification = notificationRepository.save(notification);
        
        try {
            // Send email
            emailService.sendEmail(recipientEmail, subject, message);
            // Mark as sent
            notification.setSent(true);
            notification.setSentAt(LocalDateTime.now());
            notificationRepository.save(notification);
        } catch (Exception e) {
            // Log error but don't stop the process
            System.err.println("Failed to send email: " + e.getMessage());
        }
    }
    
    @Override
    public void sendAiReportDelivery(String recipientEmail, String reportDetails) {
        String subject = "AI Report Delivery";
        String message = "<h2>AI Report Delivered</h2>" +
                "<p>Your AI report is ready for review.</p>" +
                "<p><strong>Details:</strong></p>" +
                "<p>" + reportDetails + "</p>";
        
        // Create and save notification
        Notification notification = new Notification(recipientEmail, "AI_REPORT_DELIVERY", subject, message);
        notification = notificationRepository.save(notification);
        
        try {
            // Send email
            emailService.sendEmail(recipientEmail, subject, message);
            // Mark as sent
            notification.setSent(true);
            notification.setSentAt(LocalDateTime.now());
            notificationRepository.save(notification);
        } catch (Exception e) {
            // Log error but don't stop the process
            System.err.println("Failed to send email: " + e.getMessage());
        }
    }
    
    @Override
    public Notification saveNotification(Notification notification) {
        return notificationRepository.save(notification);
    }
    
    @Override
    public List<Notification> getNotificationsByRecipient(String recipientEmail) {
        return notificationRepository.findByRecipientEmail(recipientEmail);
    }
    
    @Override
    public void markAsSent(Long notificationId) {
        Notification notification = notificationRepository.findById(notificationId)
                .orElseThrow(() -> new RuntimeException("Notification not found"));
        notification.setSent(true);
        notification.setSentAt(LocalDateTime.now());
        notificationRepository.save(notification);
    }
}