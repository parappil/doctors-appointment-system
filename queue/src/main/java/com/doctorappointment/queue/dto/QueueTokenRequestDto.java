package com.doctorappointment.queue.dto;

import java.time.LocalDateTime;

public class QueueTokenRequestDto {
    private String patientName;
    private Long patientId;
    private Long doctorId;
    private Long clinicId;
    private LocalDateTime appointmentDate;
    private Boolean isWalkIn = true;
    
    // Constructors
    public QueueTokenRequestDto() {}
    
    public QueueTokenRequestDto(String patientName, Long patientId, Long doctorId, 
                                Long clinicId, LocalDateTime appointmentDate, Boolean isWalkIn) {
        this.patientName = patientName;
        this.patientId = patientId;
        this.doctorId = doctorId;
        this.clinicId = clinicId;
        this.appointmentDate = appointmentDate;
        this.isWalkIn = isWalkIn;
    }

    // Getters and Setters
    public String getPatientName() {
        return patientName;
    }

    public void setPatientName(String patientName) {
        this.patientName = patientName;
    }

    public Long getPatientId() {
        return patientId;
    }

    public void setPatientId(Long patientId) {
        this.patientId = patientId;
    }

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

    public LocalDateTime getAppointmentDate() {
        return appointmentDate;
    }

    public void setAppointmentDate(LocalDateTime appointmentDate) {
        this.appointmentDate = appointmentDate;
    }

    public Boolean getIsWalkIn() {
        return isWalkIn;
    }

    public void setIsWalkIn(Boolean walkIn) {
        isWalkIn = walkIn;
    }
}