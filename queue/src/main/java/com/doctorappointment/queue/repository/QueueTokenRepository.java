package com.doctorappointment.queue.repository;

import com.doctorappointment.queue.model.QueueToken;
import com.doctorappointment.queue.model.QueueStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface QueueTokenRepository extends JpaRepository<QueueToken, Long> {
    
    @Query("SELECT qt FROM QueueToken qt WHERE qt.clinicId = :clinicId AND qt.doctorId = :doctorId " +
           "AND DATE(qt.appointmentDate) = DATE(:appointmentDate) " +
           "ORDER BY qt.appointmentDate ASC")
    List<QueueToken> findByClinicAndDoctorAndDate(@Param("clinicId") Long clinicId,
                                                  @Param("doctorId") Long doctorId,
                                                  @Param("appointmentDate") LocalDateTime appointmentDate);
    
    @Query("SELECT qt FROM QueueToken qt WHERE qt.clinicId = :clinicId AND qt.doctorId = :doctorId " +
           "AND DATE(qt.appointmentDate) = DATE(:appointmentDate) " +
           "AND qt.status IN :statuses " +
           "ORDER BY qt.appointmentDate ASC")
    List<QueueToken> findByClinicDoctorDateAndStatuses(@Param("clinicId") Long clinicId,
                                                       @Param("doctorId") Long doctorId,
                                                       @Param("appointmentDate") LocalDateTime appointmentDate,
                                                       @Param("statuses") List<QueueStatus> statuses);
    
    @Query("SELECT qt FROM QueueToken qt WHERE qt.clinicId = :clinicId AND qt.doctorId = :doctorId " +
           "AND DATE(qt.appointmentDate) = DATE(:appointmentDate) " +
           "ORDER BY qt.appointmentDate ASC")
    List<QueueToken> findCurrentQueue(@Param("clinicId") Long clinicId,
                                      @Param("doctorId") Long doctorId,
                                      @Param("appointmentDate") LocalDateTime appointmentDate);
}