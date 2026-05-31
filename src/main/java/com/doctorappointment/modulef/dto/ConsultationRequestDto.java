package com.doctorappointment.modulef.dto;

public class ConsultationRequestDto {
    private Long appointmentId;
    private String diagnosis;
    private String notes;
    private String treatment;

    // Constructors
    public ConsultationRequestDto() {}

    public ConsultationRequestDto(Long appointmentId, String diagnosis, String notes, String treatment) {
        this.appointmentId = appointmentId;
        this.diagnosis = diagnosis;
        this.notes = notes;
        this.treatment = treatment;
    }

    // Getters and setters
    public Long getAppointmentId() {
        return appointmentId;
    }

    public void setAppointmentId(Long appointmentId) {
        this.appointmentId = appointmentId;
    }

    public String getDiagnosis() {
        return diagnosis;
    }

    public void setDiagnosis(String diagnosis) {
        this.diagnosis = diagnosis;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public String getTreatment() {
        return treatment;
    }

    public void setTreatment(String treatment) {
        this.treatment = treatment;
    }
}