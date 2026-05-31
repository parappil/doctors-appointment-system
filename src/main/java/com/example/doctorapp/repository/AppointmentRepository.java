package com.example.doctorapp.repository;

import com.example.doctorapp.model.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface AppointmentRepository extends JpaRepository<Appointment, Long> {
    List<Appointment> findByDoctorIdAndStatus(Long doctorId, String status);
    
    List<Appointment> findByPatientIdAndStatus(Long patientId, String status);
    
    @Query("SELECT a FROM Appointment a WHERE a.scheduleId = :scheduleId " +
           "AND a.slotStartTime >= :startTime AND a.slotEndTime <= :endTime " +
           "AND a.status = 'Scheduled'")
    List<Appointment> findAppointmentsInSlot(
            @Param("scheduleId") Long scheduleId,
            @Param("startTime") LocalDateTime startTime,
            @Param("endTime") LocalDateTime endTime);
    
    @Query("SELECT a FROM Appointment a WHERE a.doctorId = :doctorId " +
           "AND a.slotStartTime >= :startTime AND a.slotEndTime <= :endTime " +
           "AND a.status = 'Scheduled'")
    List<Appointment> findDoctorAppointmentsInTimeRange(
            @Param("doctorId") Long doctorId,
            @Param("startTime") LocalDateTime startTime,
            @Param("endTime") LocalDateTime endTime);
    
    Optional<Appointment> findByIdAndStatus(Long id, String status);
}