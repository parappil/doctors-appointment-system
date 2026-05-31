package com.doctorappointment.queue.dto;

import com.doctorappointment.queue.model.QueueStatus;
import java.time.LocalDateTime;

public class QueueTokenDto {
    private Long id;
    private String tokenNumber;
    private String patientName;
    private Long patientId;
    private Long doctorId;
    private Long clinicId;
    private LocalDateTime appointmentDate;
    private QueueStatus status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private Integer expectedWaitTimeMinutes;
    private Boolean isWalkIn;

    // Constructors
    public QueueTokenDto() {}

    public QueueTokenDto(Long id, String tokenNumber, String patientName, Long patientId, 
                         Long doctorId, Long clinicId, LocalDateTime appointmentDate, 
                         QueueStatus status, LocalDateTime createdAt, LocalDateTime updatedAt,
                         Integer expectedWaitTimeMinutes, Boolean isWalkIn) {
        this.id = id;
        this.tokenNumber = tokenNumber;
        this.patientName = patientName;
        this.patientId = patientId;
        this.doctorId = doctorId;
        this.clinicId = clinicId;
        this.appointmentDate = appointmentDate;
        this.status = status;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.expectedWaitTimeMinutes = expectedWaitTimeMinutes;
        this.isWalkIn = isWalkIn;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTokenNumber() {
        return tokenNumber;
    }

    public void setTokenNumber(String tokenNumber) {
        this.tokenNumber = tokenNumber;
    }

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

    public QueueStatus getStatus() {
        return status;
    }

    public void setStatus(QueueStatus status) {
        this.status = status;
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

    public Integer getExpectedWaitTimeMinutes() {
        return expectedWaitTimeMinutes;
    }

    public void setExpectedWaitTimeMinutes(Integer expectedWaitTimeMinutes) {
        this.expectedWaitTimeMinutes = expectedWaitTimeMinutes;
    }

    public Boolean getIsWalkIn() {
        return isWalkIn;
    }

    public void setIsWalkIn(Boolean walkIn) {
        isWalkIn = walkIn;
    }
}