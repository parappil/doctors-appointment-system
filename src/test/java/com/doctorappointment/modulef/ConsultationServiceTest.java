package com.doctorappointment.modulef;

import com.doctorappointment.modulef.dto.*;
import com.doctorappointment.modulef.entity.Consultation;
import com.doctorappointment.modulef.entity.AIInsight;
import com.doctorappointment.modulef.repository.ConsultationRepository;
import com.doctorappointment.modulef.repository.AIInsightRepository;
import com.doctorappointment.modulef.service.impl.ConsultationServiceImpl;
import com.doctorappointment.modulef.service.impl.AIInsightServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class ConsultationServiceTest {

    @Mock
    private ConsultationRepository consultationRepository;

    @Mock
    private AIInsightRepository aiInsightRepository;

    @Mock
    private AIInsightServiceImpl aiInsightService;

    @InjectMocks
    private ConsultationServiceImpl consultationService;

    private Consultation consultation;
    private ConsultationRequestDto consultationRequestDto;
    private AIInsight aiInsight;

    @BeforeEach
    void setUp() {
        consultation = new Consultation(1L, "Headache", "Patient presents with mild headache", "Prescribed pain medication");
        consultation.setId(1L);
        consultation.setCreatedAt(LocalDateTime.now());
        consultation.setUpdatedAt(LocalDateTime.now());

        consultationRequestDto = new ConsultationRequestDto(1L, "Headache", "Patient presents with mild headache", "Prescribed pain medication");

        aiInsight = new AIInsight(1L, "Consultation insights for headache treatment", "GENERAL", 0.8);
        aiInsight.setId(1L);
        aiInsight.setCreatedAt(LocalDateTime.now());
    }

    @Test
    void testCreateConsultation() {
        // Given
        when(consultationRepository.save(any(Consultation.class))).thenReturn(consultation);

        // When
        ConsultationDto result = consultationService.createConsultation(consultationRequestDto);

        // Then
        assertNotNull(result);
        assertEquals(1L, result.getId());
        assertEquals(1L, result.getAppointmentId());
        assertEquals("Headache", result.getDiagnosis());
        verify(consultationRepository, times(1)).save(any(Consultation.class));
    }

    @Test
    void testGetConsultationByAppointmentId() {
        // Given
        when(consultationRepository.findByAppointmentId(1L)).thenReturn(Optional.of(consultation));

        // When
        ConsultationDto result = consultationService.getConsultationByAppointmentId(1L);

        // Then
        assertNotNull(result);
        assertEquals(1L, result.getId());
        verify(consultationRepository, times(1)).findByAppointmentId(1L);
    }

    @Test
    void testGetConsultationByAppointmentIdNotFound() {
        // Given
        when(consultationRepository.findByAppointmentId(999L)).thenReturn(Optional.empty());

        // When
        ConsultationDto result = consultationService.getConsultationByAppointmentId(999L);

        // Then
        assertNull(result);
        verify(consultationRepository, times(1)).findByAppointmentId(999L);
    }

    @Test
    void testGetAllConsultations() {
        // Given
        when(consultationRepository.findAll()).thenReturn(Arrays.asList(consultation));

        // When
        java.util.List<ConsultationDto> result = consultationService.getAllConsultations();

        // Then
        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals(1L, result.get(0).getId());
        verify(consultationRepository, times(1)).findAll();
    }

    @Test
    void testGetAIInsightsByConsultationId() {
        // Given
        when(aiInsightRepository.findByConsultationId(1L)).thenReturn(Arrays.asList(aiInsight));

        // When
        java.util.List<AIInsightDto> result = consultationService.getAIInsightsByConsultationId(1L);

        // Then
        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals(1L, result.get(0).getId());
        verify(aiInsightRepository, times(1)).findByConsultationId(1L);
    }

    @Test
    void testGenerateAIInsightsForConsultation() {
        // Given
        when(consultationRepository.findById(1L)).thenReturn(Optional.of(consultation));
        when(aiInsightService.generateInsights(anyString(), anyString())).thenReturn(Arrays.asList("Test insight 1", "Test insight 2"));

        // When
        java.util.List<AIInsightDto> result = consultationService.generateAIInsightsForConsultation(1L);

        // Then
        assertNotNull(result);
        assertEquals(3, result.size()); // 3 insights (1 general + 1 treatment + 1 diagnosis)
        verify(consultationRepository, times(1)).findById(1L);
        verify(aiInsightService, times(1)).generateInsights(anyString(), anyString());
    }
}