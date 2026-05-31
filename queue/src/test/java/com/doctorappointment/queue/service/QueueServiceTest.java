package com.doctorappointment.queue.service;

import com.doctorappointment.queue.model.QueueToken;
import com.doctorappointment.queue.model.QueueStatus;
import com.doctorappointment.queue.repository.QueueTokenRepository;
import com.doctorappointment.queue.service.impl.QueueServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.time.LocalDateTime;
import java.util.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class QueueServiceTest {
    
    private QueueService queueService;
    private QueueTokenRepository mockRepository;
    
    @BeforeEach
    void setUp() {
        mockRepository = Mockito.mock(QueueTokenRepository.class);
        queueService = new QueueServiceImpl(mockRepository);
    }
    
    @Test
    void testRegisterWalkIn() {
        // Given
        QueueToken walkInToken = new QueueToken();
        walkInToken.setPatientName("John Doe");
        walkInToken.setPatientId(1L);
        walkInToken.setDoctorId(2L);
        walkInToken.setClinicId(3L);
        walkInToken.setAppointmentDate(LocalDateTime.now());
        walkInToken.setIsWalkIn(true);
        
        // When
        when(mockRepository.save(any(QueueToken.class))).thenAnswer(invocation -> invocation.getArgument(0));
        
        QueueToken result = queueService.registerWalkIn(walkInToken);
        
        // Then
        assertNotNull(result);
        assertEquals(QueueStatus.PENDING, result.getStatus());
        assertTrue(result.getIsWalkIn());
        assertNotNull(result.getTokenNumber());
    }
    
    @Test
    void testGetCurrentQueue() {
        // Given
        Long clinicId = 1L;
        Long doctorId = 2L;
        LocalDateTime appointmentDate = LocalDateTime.now();
        
        List<QueueToken> appointments = Arrays.asList(
                new QueueToken("TK-1-2-20230517T1000", "Patient A", 1L, 2L, 1L, 
                        LocalDateTime.of(2023, 5, 17, 10, 0), QueueStatus.PENDING, false),
                new QueueToken("TK-1-2-20230517T1100", "Patient B", 2L, 2L, 1L, 
                        LocalDateTime.of(2023, 5, 17, 11, 0), QueueStatus.PENDING, false)
        );
        
        List<QueueToken> walkIns = Arrays.asList(
                new QueueToken("TK-1-2-20230517T1030", "Patient C", 3L, 2L, 1L, 
                        LocalDateTime.of(2023, 5, 17, 10, 30), QueueStatus.PENDING, true)
        );
        
        // When
        when(mockRepository.findByClinicAndDoctorAndDate(clinicId, doctorId, appointmentDate))
                .thenReturn(appointments);
        when(mockRepository.findCurrentQueue(clinicId, doctorId, appointmentDate))
                .thenReturn(walkIns);
        
        List<QueueToken> result = queueService.getCurrentQueue(clinicId, doctorId, appointmentDate);
        
        // Then
        assertNotNull(result);
        assertEquals(3, result.size());
        
        // Verify ordering - appointments first, then walk-ins
        assertEquals("TK-1-2-20230517T1000", result.get(0).getTokenNumber());
        assertEquals("TK-1-2-20230517T1030", result.get(1).getTokenNumber());
        assertEquals("TK-1-2-20230517T1100", result.get(2).getTokenNumber());
    }
    
    @Test
    void testUpdateTokenStatus() {
        // Given
        Long tokenId = 1L;
        QueueStatus newStatus = QueueStatus.ARRIVED;
        
        QueueToken existingToken = new QueueToken();
        existingToken.setId(tokenId);
        existingToken.setStatus(QueueStatus.PENDING);
        
        // When
        when(mockRepository.findById(tokenId)).thenReturn(Optional.of(existingToken));
        when(mockRepository.save(any(QueueToken.class))).thenAnswer(invocation -> invocation.getArgument(0));
        
        QueueToken result = queueService.updateTokenStatus(tokenId, newStatus);
        
        // Then
        assertNotNull(result);
        assertEquals(newStatus, result.getStatus());
    }
    
    @Test
    void testCalculateExpectedWaitTime() {
        // Given
        QueueToken currentToken = new QueueToken();
        currentToken.setId(1L);
        currentToken.setTokenNumber("TK-1-2-20230517T1030");
        currentToken.setStatus(QueueStatus.PENDING);
        
        QueueToken token1 = new QueueToken("TK-1-2-20230517T1000", "Patient A", 1L, 2L, 1L, 
                LocalDateTime.of(2023, 5, 17, 10, 0), QueueStatus.ARRIVED, false);
        token1.setId(2L);
        
        QueueToken token2 = new QueueToken("TK-1-2-20230517T1030", "Patient C", 3L, 2L, 1L, 
                LocalDateTime.of(2023, 5, 17, 10, 30), QueueStatus.PENDING, true);
        token2.setId(1L);
        
        List<QueueToken> queue = Arrays.asList(token1, token2);
        
        // When
        int waitTime = queueService.calculateExpectedWaitTime(queue, currentToken);
        
        // Then
        assertEquals(30, waitTime); // 30 minutes for the first patient who is arrived
    }
    
    @Test
    void testGetQueueForDoctorClinicDay() {
        // Given
        Long doctorId = 1L;
        Long clinicId = 2L;
        LocalDateTime date = LocalDateTime.now();
        
        List<QueueStatus> activeStatuses = Arrays.asList(QueueStatus.PENDING, QueueStatus.ARRIVED, QueueStatus.IN_CONSULT);
        
        List<QueueToken> expectedTokens = Arrays.asList(
                new QueueToken("TK-1-2-20230517T1000", "Patient A", 1L, 1L, 2L, 
                        LocalDateTime.of(2023, 5, 17, 10, 0), QueueStatus.PENDING, false),
                new QueueToken("TK-1-2-20230517T1030", "Patient B", 2L, 1L, 2L, 
                        LocalDateTime.of(2023, 5, 17, 10, 30), QueueStatus.ARRIVED, true)
        );
        
        // When
        when(mockRepository.findByClinicDoctorDateAndStatuses(clinicId, doctorId, date, activeStatuses))
                .thenReturn(expectedTokens);
        
        List<QueueToken> result = queueService.getQueueForDoctorClinicDay(doctorId, clinicId, date);
        
        // Then
        assertNotNull(result);
        assertEquals(2, result.size());
    }
}