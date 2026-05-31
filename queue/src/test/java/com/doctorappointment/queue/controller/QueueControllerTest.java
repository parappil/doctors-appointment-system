package com.doctorappointment.queue.controller;

import com.doctorappointment.queue.model.QueueToken;
import com.doctorappointment.queue.model.QueueStatus;
import com.doctorappointment.queue.service.QueueService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(QueueController.class)
class QueueControllerTest {
    
    @Autowired
    private MockMvc mockMvc;
    
    @MockBean
    private QueueService queueService;
    
    @Test
    void testRegisterWalkIn() throws Exception {
        // Given
        QueueToken walkInToken = new QueueToken();
        walkInToken.setPatientName("John Doe");
        walkInToken.setPatientId(1L);
        walkInToken.setDoctorId(2L);
        walkInToken.setClinicId(3L);
        walkInToken.setAppointmentDate(LocalDateTime.now());
        walkInToken.setStatus(QueueStatus.PENDING);
        
        when(queueService.registerWalkIn(any(QueueToken.class))).thenReturn(walkInToken);
        
        // When & Then
        mockMvc.perform(post("/api/queue/walk-ins")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"patientName\":\"John Doe\",\"patientId\":1,\"doctorId\":2,\"clinicId\":3,\"appointmentDate\":\"2023-05-17T10:00:00\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.patientName").value("John Doe"));
    }
    
    @Test
    void testGetCurrentQueue() throws Exception {
        // Given
        QueueToken token1 = new QueueToken("TK-1-2-20230517T1000", "Patient A", 1L, 2L, 1L, 
                LocalDateTime.of(2023, 5, 17, 10, 0), QueueStatus.ARRIVED, false);
        QueueToken token2 = new QueueToken("TK-1-2-20230517T1030", "Patient B", 2L, 2L, 1L, 
                LocalDateTime.of(2023, 5, 17, 10, 30), QueueStatus.PENDING, true);
        
        List<QueueToken> queue = Arrays.asList(token1, token2);
        
        when(queueService.getCurrentQueue(eq(1L), eq(2L), any(LocalDateTime.class))).thenReturn(queue);
        
        // When & Then
        mockMvc.perform(get("/api/queue/queue")
                .param("clinicId", "1")
                .param("doctorId", "2")
                .param("appointmentDate", "2023-05-17T10:00:00"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].tokenNumber").value("TK-1-2-20230517T1000"))
                .andExpect(jsonPath("$[1].tokenNumber").value("TK-1-2-20230517T1030"));
    }
    
    @Test
    void testUpdateTokenStatus() throws Exception {
        // Given
        QueueToken updatedToken = new QueueToken();
        updatedToken.setId(1L);
        updatedToken.setTokenNumber("TK-1-2-20230517T1000");
        updatedToken.setStatus(QueueStatus.ARRIVED);
        
        when(queueService.updateTokenStatus(1L, QueueStatus.ARRIVED)).thenReturn(updatedToken);
        
        // When & Then
        mockMvc.perform(put("/api/queue/tokens/1/status")
                .param("status", "ARRIVED"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("ARRIVED"));
    }
}