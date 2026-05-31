package com.doctorappointment.queue.service.impl;

import com.doctorappointment.queue.model.QueueStatus;
import com.doctorappointment.queue.model.QueueToken;
import com.doctorappointment.queue.repository.QueueTokenRepository;
import com.doctorappointment.queue.service.QueueService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.*;

@Service
public class QueueServiceImpl implements QueueService {
    
    private final QueueTokenRepository queueTokenRepository;

    @Autowired
    public QueueServiceImpl(QueueTokenRepository queueTokenRepository) {
        this.queueTokenRepository = queueTokenRepository;
    }
    
    public QueueToken registerWalkIn(QueueToken walkInToken) {
        // Generate a unique token number
        String tokenNumber = generateTokenNumber(walkInToken.getClinicId(), walkInToken.getDoctorId(), walkInToken.getAppointmentDate());
        walkInToken.setTokenNumber(tokenNumber);
        walkInToken.setStatus(QueueStatus.PENDING);
        walkInToken.setIsWalkIn(true);
        
        return queueTokenRepository.save(walkInToken);
    }
    
    public List<QueueToken> getCurrentQueue(Long clinicId, Long doctorId, LocalDateTime appointmentDate) {
        List<QueueToken> appointments = queueTokenRepository.findByClinicAndDoctorAndDate(clinicId, doctorId, appointmentDate);
        List<QueueToken> walkIns = queueTokenRepository.findCurrentQueue(clinicId, doctorId, appointmentDate);
        
        // Merge and sort by appointment date (appointments first, then walk-ins)
        List<QueueToken> mergedQueue = new ArrayList<>();
        mergedQueue.addAll(appointments);
        mergedQueue.addAll(walkIns);
        
        // Sort by appointment date to get proper queue order
        mergedQueue.sort(Comparator.comparing(QueueToken::getAppointmentDate));
        
        return mergedQueue;
    }
    
    public QueueToken updateTokenStatus(Long tokenId, QueueStatus newStatus) {
        QueueToken token = queueTokenRepository.findById(tokenId)
                .orElseThrow(() -> new RuntimeException("Token not found with id: " + tokenId));
        
        token.setStatus(newStatus);
        
        return queueTokenRepository.save(token);
    }
    
    public QueueToken updateTokenStatus(QueueToken token, QueueStatus newStatus) {
        token.setStatus(newStatus);
        return queueTokenRepository.save(token);
    }
    
    public int calculateExpectedWaitTime(List<QueueToken> queue, QueueToken currentToken) {
        int totalWaitTime = 0;
        
        // If token is already completed or no-show, wait time is 0
        if (currentToken.getStatus() == QueueStatus.COMPLETED || 
            currentToken.getStatus() == QueueStatus.NO_SHOW) {
            return 0;
        }
        
        // Calculate cumulative wait time for tokens that come before the current token
        for (QueueToken token : queue) {
            if (Objects.equals(token.getId(), currentToken.getId())) {
                break;
            }
            
            // Skip tokens that are already completed or no-show
            if (token.getStatus() == QueueStatus.COMPLETED || token.getStatus() == QueueStatus.NO_SHOW) {
                continue;
            }
            
            // For tokens that are in consulting or arrived, add 30 minutes as average consultation time
            if (token.getStatus() == QueueStatus.IN_CONSULT || token.getStatus() == QueueStatus.ARRIVED) {
                totalWaitTime += 30;
            } else if (token.getStatus() == QueueStatus.PENDING) {
                // Pending tokens might be waiting, but we could consider them as 0 wait for simplicity
                totalWaitTime += 0; 
            }
        }
        
        return totalWaitTime;
    }
    
    private String generateTokenNumber(Long clinicId, Long doctorId, LocalDateTime appointmentDate) {
        // Simple token generation: clinicId-doctorId-date-time
        return String.format("TK-%d-%d-%s", clinicId, doctorId, 
                appointmentDate.toString().replace("-", "").replace("T", "").replace(":", ""));
    }
    
    public List<QueueToken> getQueueForDoctorClinicDay(Long doctorId, Long clinicId, LocalDateTime date) {
        // Get upcoming tokens that are not completed or no-show
        List<QueueStatus> activeStatuses = Arrays.asList(QueueStatus.PENDING, QueueStatus.ARRIVED, QueueStatus.IN_CONSULT);
        
        return queueTokenRepository.findByClinicDoctorDateAndStatuses(clinicId, doctorId, date, activeStatuses);
    }
}