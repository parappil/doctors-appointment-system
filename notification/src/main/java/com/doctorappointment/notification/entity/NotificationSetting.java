package com.doctorappointment.notification.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "notification_settings")
public class NotificationSetting {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "user_email", nullable = false)
    private String userEmail;
    
    @Column(name = "appointment_confirmation_enabled", nullable = false)
    private Boolean appointmentConfirmationEnabled = true;
    
    @Column(name = "appointment_reminder_enabled", nullable = false)
    private Boolean appointmentReminderEnabled = true;
    
    @Column(name = "queue_status_change_enabled", nullable = false)
    private Boolean queueStatusChangeEnabled = true;
    
    @Column(name = "ai_report_delivery_enabled", nullable = false)
    private Boolean aiReportDeliveryEnabled = true;
    
    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt = LocalDateTime.now();
    
    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt = LocalDateTime.now();
    
    // Constructors
    public NotificationSetting() {}
    
    public NotificationSetting(String userEmail) {
        this.userEmail = userEmail;
    }
    
    // Getters and Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getUserEmail() {
        return userEmail;
    }
    
    public void setUserEmail(String userEmail) {
        this.userEmail = userEmail;
    }
    
    public Boolean getAppointmentConfirmationEnabled() {
        return appointmentConfirmationEnabled;
    }
    
    public void setAppointmentConfirmationEnabled(Boolean appointmentConfirmationEnabled) {
        this.appointmentConfirmationEnabled = appointmentConfirmationEnabled;
    }
    
    public Boolean getAppointmentReminderEnabled() {
        return appointmentReminderEnabled;
    }
    
    public void setAppointmentReminderEnabled(Boolean appointmentReminderEnabled) {
        this.appointmentReminderEnabled = appointmentReminderEnabled;
    }
    
    public Boolean getQueueStatusChangeEnabled() {
        return queueStatusChangeEnabled;
    }
    
    public void setQueueStatusChangeEnabled(Boolean queueStatusChangeEnabled) {
        this.queueStatusChangeEnabled = queueStatusChangeEnabled;
    }
    
    public Boolean getAiReportDeliveryEnabled() {
        return aiReportDeliveryEnabled;
    }
    
    public void setAiReportDeliveryEnabled(Boolean aiReportDeliveryEnabled) {
        this.aiReportDeliveryEnabled = aiReportDeliveryEnabled;
    }
    
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
    
    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
    
    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }
    
    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }
}