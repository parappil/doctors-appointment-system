package com.doctorappointment.notification.dto;

public class NotificationSettingDto {
    
    private String userEmail;
    private Boolean appointmentConfirmationEnabled;
    private Boolean appointmentReminderEnabled;
    private Boolean queueStatusChangeEnabled;
    private Boolean aiReportDeliveryEnabled;
    
    // Constructors
    public NotificationSettingDto() {}
    
    public NotificationSettingDto(String userEmail, Boolean appointmentConfirmationEnabled, 
                                 Boolean appointmentReminderEnabled, Boolean queueStatusChangeEnabled, 
                                 Boolean aiReportDeliveryEnabled) {
        this.userEmail = userEmail;
        this.appointmentConfirmationEnabled = appointmentConfirmationEnabled;
        this.appointmentReminderEnabled = appointmentReminderEnabled;
        this.queueStatusChangeEnabled = queueStatusChangeEnabled;
        this.aiReportDeliveryEnabled = aiReportDeliveryEnabled;
    }
    
    // Getters and Setters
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
}