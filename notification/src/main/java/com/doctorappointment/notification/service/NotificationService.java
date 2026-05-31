package com.doctorappointment.notification.service;

import com.doctorappointment.notification.entity.Notification;
import java.util.List;

public interface NotificationService {
    
    /**
     * Send appointment confirmation notification
     * @param recipientEmail email of recipient
     * @param appointmentDetails details of the appointment
     */
    void sendAppointmentConfirmation(String recipientEmail, String appointmentDetails);
    
    /**
     * Send appointment reminder notification
     * @param recipientEmail email of recipient
     * @param appointmentDetails details of the appointment
     */
    void sendAppointmentReminder(String recipientEmail, String appointmentDetails);
    
    /**
     * Send queue token status change notification
     * @param recipientEmail email of recipient
     * @param queueTokenDetails details of the queue token
     * @param status new status
     */
    void sendQueueTokenStatusChange(String recipientEmail, String queueTokenDetails, String status);
    
    /**
     * Send AI report delivery notification
     * @param recipientEmail email of recipient
     * @param reportDetails details of the AI report
     */
    void sendAiReportDelivery(String recipientEmail, String reportDetails);
    
    /**
     * Save notification to database
     * @param notification notification entity to save
     * @return saved notification entity
     */
    Notification saveNotification(Notification notification);
    
    /**
     * Get all notifications for a recipient
     * @param recipientEmail email of recipient
     * @return list of notifications
     */
    List<Notification> getNotificationsByRecipient(String recipientEmail);
    
    /**
     * Mark notification as sent
     * @param notificationId ID of notification
     */
    void markAsSent(Long notificationId);
}