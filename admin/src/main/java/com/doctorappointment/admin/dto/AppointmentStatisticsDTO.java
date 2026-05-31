package com.doctorappointment.admin.dto;

import java.time.LocalDateTime;
import java.util.Map;

public class AppointmentStatisticsDTO {
    private Long doctorId;
    private Long clinicId;
    private long totalAppointments;
    private long completedAppointments;
    private long pendingAppointments;
    private long cancelledAppointments;
    private Map<String, Long> appointmentByStatus;
    private double averageDuration;
    private LocalDateTime periodStart;
    private LocalDateTime periodEnd;
    
    // Constructors
    public AppointmentStatisticsDTO() {}
    
    public AppointmentStatisticsDTO(Long doctorId, Long clinicId, long totalAppointments, long completedAppointments, long pendingAppointments, 
                                   long cancelledAppointments, Map<String, Long> appointmentByStatus, double averageDuration, 
                                   LocalDateTime periodStart, LocalDateTime periodEnd) {
        this.doctorId = doctorId;
        this.clinicId = clinicId;
        this.totalAppointments = totalAppointments;
        this.completedAppointments = completedAppointments;
        this.pendingAppointments = pendingAppointments;
        this.cancelledAppointments = cancelledAppointments;
        this.appointmentByStatus = appointmentByStatus;
        this.averageDuration = averageDuration;
        this.periodStart = periodStart;
        this.periodEnd = periodEnd;
    }
    
    // Getters and Setters
    public Long getDoctorId() {
        return doctorId;
    }
    
    public void setDoctorId(Long doctorId) {
        this.doctorId = doctorId;
    }
    
    public Long getClinicId() {
        return clinicId;
    }
    
    public void setClinicId(Long clinicId) {
        this.clinicId = clinicId;
    }
    
    public long getTotalAppointments() {
        return totalAppointments;
    }
    
    public void setTotalAppointments(long totalAppointments) {
        this.totalAppointments = totalAppointments;
    }
    
    public long getCompletedAppointments() {
        return completedAppointments;
    }
    
    public void setCompletedAppointments(long completedAppointments) {
        this.completedAppointments = completedAppointments;
    }
    
    public long getPendingAppointments() {
        return pendingAppointments;
    }
    
    public void setPendingAppointments(long pendingAppointments) {
        this.pendingAppointments = pendingAppointments;
    }
    
    public long getCancelledAppointments() {
        return cancelledAppointments;
    }
    
    public void setCancelledAppointments(long cancelledAppointments) {
        this.cancelledAppointments = cancelledAppointments;
    }
    
    public Map<String, Long> getAppointmentByStatus() {
        return appointmentByStatus;
    }
    
    public void setAppointmentByStatus(Map<String, Long> appointmentByStatus) {
        this.appointmentByStatus = appointmentByStatus;
    }
    
    public double getAverageDuration() {
        return averageDuration;
    }
    
    public void setAverageDuration(double averageDuration) {
        this.averageDuration = averageDuration;
    }
    
    public LocalDateTime getPeriodStart() {
        return periodStart;
    }
    
    public void setPeriodStart(LocalDateTime periodStart) {
        this.periodStart = periodStart;
    }
    
    public LocalDateTime getPeriodEnd() {
        return periodEnd;
    }
    
    public void setPeriodEnd(LocalDateTime periodEnd) {
        this.periodEnd = periodEnd;
    }
}