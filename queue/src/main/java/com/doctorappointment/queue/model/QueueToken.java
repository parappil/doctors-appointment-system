package com.doctorappointment.queue.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "queue_tokens")
public class QueueToken {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "token_number", nullable = false)
    private String tokenNumber;

    @Column(name = "patient_name", nullable = false)
    private String patientName;

    @Column(name = "patient_id", nullable = false)
    private Long patientId;

    @Column(name = "doctor_id", nullable = false)
    private Long doctorId;

    @Column(name = "clinic_id", nullable = false)
    private Long clinicId;

    @Column(name = "appointment_date", nullable = false)
    private LocalDateTime appointmentDate;

    @Column(name = "status", nullable = false)
    @Enumerated(EnumType.STRING)
    private QueueStatus status;

    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;

    @Column(name = "expected_wait_time_minutes")
    private Integer expectedWaitTimeMinutes;

    @Column(name = "is_walk_in")
    private Boolean isWalkIn = false;

    // Constructors
    public QueueToken() {}

    public QueueToken(String tokenNumber, String patientName, Long patientId, Long doctorId,
                      Long clinicId, LocalDateTime appointmentDate, QueueStatus status, 
                      Boolean isWalkIn) {
        this.tokenNumber = tokenNumber;
        this.patientName = patientName;
        this.patientId = patientId;
        this.doctorId = doctorId;
        this.clinicId = clinicId;
        this.appointmentDate = appointmentDate;
        this.status = status;
        this.isWalkIn = isWalkIn;
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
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
        this.updatedAt = LocalDateTime.now();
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

    @Override
    public String toString() {
        return "QueueToken{" +
                "id=" + id +
                ", tokenNumber='" + tokenNumber + '\'' +
                ", patientName='" + patientName + '\'' +
                ", patientId=" + patientId +
                ", doctorId=" + doctorId +
                ", clinicId=" + clinicId +
                ", appointmentDate=" + appointmentDate +
                ", status=" + status +
                ", createdAt=" + createdAt +
                ", updatedAt=" + updatedAt +
                ", expectedWaitTimeMinutes=" + expectedWaitTimeMinutes +
                ", isWalkIn=" + isWalkIn +
                '}';
    }
}