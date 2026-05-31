package com.doctorappointment.queue.service;

import com.doctorappointment.queue.model.QueueToken;
import com.doctorappointment.queue.model.QueueStatus;

import java.time.LocalDateTime;
import java.util.List;

public interface QueueService {
    
    QueueToken registerWalkIn(QueueToken walkInToken);
    
    List<QueueToken> getCurrentQueue(Long clinicId, Long doctorId, LocalDateTime appointmentDate);
    
    QueueToken updateTokenStatus(Long tokenId, QueueStatus newStatus);
    
    QueueToken updateTokenStatus(QueueToken token, QueueStatus newStatus);
    
    int calculateExpectedWaitTime(List<QueueToken> queue, QueueToken currentToken);
    
    List<QueueToken> getQueueForDoctorClinicDay(Long doctorId, Long clinicId, LocalDateTime date);
}