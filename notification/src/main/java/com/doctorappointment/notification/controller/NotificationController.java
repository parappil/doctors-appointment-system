package com.doctorappointment.notification.controller;

import com.doctorappointment.notification.entity.Notification;
import com.doctorappointment.notification.service.NotificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/notifications")
@CrossOrigin(origins = "*")
public class NotificationController {
    
    @Autowired
    private NotificationService notificationService;
    
    /**
     * Get all notifications for a recipient
     * @param recipientEmail email of the recipient
     * @return list of notifications
     */
    @GetMapping("/recipient/{recipientEmail}")
    public ResponseEntity<List<Notification>> getNotificationsByRecipient(@PathVariable String recipientEmail) {
        List<Notification> notifications = notificationService.getNotificationsByRecipient(recipientEmail);
        return ResponseEntity.ok(notifications);
    }
    
    /**
     * Manually send appointment confirmation (for testing)
     * @param recipientEmail email of recipient
     * @param appointmentDetails details of appointment
     * @return ResponseEntity
     */
    @PostMapping("/appointment/confirm")
    public ResponseEntity<String> sendAppointmentConfirmation(
            @RequestParam String recipientEmail,
            @RequestParam String appointmentDetails) {
        notificationService.sendAppointmentConfirmation(recipientEmail, appointmentDetails);
        return ResponseEntity.ok("Appointment confirmation sent");
    }
    
    /**
     * Manually send appointment reminder (for testing)
     * @param recipientEmail email of recipient
     * @param appointmentDetails details of appointment
     * @return ResponseEntity
     */
    @PostMapping("/appointment/remind")
    public ResponseEntity<String> sendAppointmentReminder(
            @RequestParam String recipientEmail,
            @RequestParam String appointmentDetails) {
        notificationService.sendAppointmentReminder(recipientEmail, appointmentDetails);
        return ResponseEntity.ok("Appointment reminder sent");
    }
    
    /**
     * Manually send queue status change notification (for testing)
     * @param recipientEmail email of recipient
     * @param queueTokenDetails details of queue token
     * @param status new status
     * @return ResponseEntity
     */
    @PostMapping("/queue/status-change")
    public ResponseEntity<String> sendQueueTokenStatusChange(
            @RequestParam String recipientEmail,
            @RequestParam String queueTokenDetails,
            @RequestParam String status) {
        notificationService.sendQueueTokenStatusChange(recipientEmail, queueTokenDetails, status);
        return ResponseEntity.ok("Queue status change notification sent");
    }
    
    /**
     * Manually send AI report delivery notification (for testing)
     * @param recipientEmail email of recipient
     * @param reportDetails details of AI report
     * @return ResponseEntity
     */
    @PostMapping("/ai/report-delivery")
    public ResponseEntity<String> sendAiReportDelivery(
            @RequestParam String recipientEmail,
            @RequestParam String reportDetails) {
        notificationService.sendAiReportDelivery(recipientEmail, reportDetails);
        return ResponseEntity.ok("AI report delivery notification sent");
    }
}