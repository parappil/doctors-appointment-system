package com.example.doctorapp.repository;

import com.example.doctorapp.model.Schedule;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface ScheduleRepository extends JpaRepository<Schedule, Long> {
    List<Schedule> findByDoctorIdAndIsActiveTrue(Long doctorId);
    
    @Query("SELECT s FROM Schedule s WHERE s.doctorId = :doctorId " +
           "AND s.startTime <= :endTime AND s.endTime >= :startTime " +
           "AND s.isActive = true")
    List<Schedule> findOverlappingSchedules(
            @Param("doctorId") Long doctorId,
            @Param("startTime") LocalDateTime startTime,
            @Param("endTime") LocalDateTime endTime);
    
    Optional<Schedule> findByIdAndIsActiveTrue(Long id);
}