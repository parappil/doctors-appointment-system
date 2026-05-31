package com.example.doctorapp.dto;

import java.time.LocalDateTime;

public class AppointmentRequestDto {
    private Long patientId;
    private Long doctorId;
    private LocalDateTime slotStartTime;
    private LocalDateTime slotEndTime;

    // Constructors
    public AppointmentRequestDto() {}

    public AppointmentRequestDto(Long patientId, Long doctorId, 
                                 LocalDateTime slotStartTime, LocalDateTime slotEndTime) {
        this.patientId = patientId;
        this.doctorId = doctorId;
        this.slotStartTime = slotStartTime;
        this.slotEndTime = slotEndTime;
    }

    // Getters and setters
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

    public LocalDateTime getSlotStartTime() {
        return slotStartTime;
    }

    public void setSlotStartTime(LocalDateTime slotStartTime) {
        this.slotStartTime = slotStartTime;
    }

    public LocalDateTime getSlotEndTime() {
        return slotEndTime;
    }

    public void setSlotEndTime(LocalDateTime slotEndTime) {
        this.slotEndTime = slotEndTime;
    }
}