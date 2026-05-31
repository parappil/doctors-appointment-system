package com.doctorappointment.modulef.service.impl;

import com.doctorappointment.modulef.dto.AIInsightDto;
import com.doctorappointment.modulef.dto.ConsultationDto;
import com.doctorappointment.modulef.dto.ConsultationRequestDto;
import com.doctorappointment.modulef.entity.Consultation;
import com.doctorappointment.modulef.repository.ConsultationRepository;
import com.doctorappointment.modulef.repository.AIInsightRepository;
import com.doctorappointment.modulef.service.ConsultationService;
import com.doctorappointment.modulef.service.AIInsightService;
import com.doctorappointment.modulef.service.OpenAIInsightService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ConsultationServiceImplTest {

    @Mock
    private ConsultationRepository consultationRepository;

    @Mock
    private AIInsightRepository aiInsightRepository;

    @Mock
    private AIInsightService aiInsightService;

    @Mock
    private OpenAIInsightService openAIInsightService;

    @InjectMocks
    private ConsultationServiceImpl consultationService;

    @BeforeEach
    void setUp() {
        // Mocking the dependencies
    }

    @Test
    void generateAIInsightsFromConsultationNotes_ShouldReturnGeneratedInsights() {
        // Arrange
        Long consultationId = 1L;
        List<AIInsightDto> expectedInsights = new ArrayList<>();
        expectedInsights.add(new AIInsightDto(null, consultationId, "Test insight 1", "TREATMENT", 0.85, null));
        expectedInsights.add(new AIInsightDto(null, consultationId, "Test insight 2", "DIAGNOSIS", 0.92, null));

        when(openAIInsightService.generateInsightsFromConsultationNotes(consultationId))
                .thenReturn(expectedInsights);

        // Act
        List<AIInsightDto> actualInsights = consultationService.generateAIInsightsFromConsultationNotes(consultationId);

        // Assert
        assertNotNull(actualInsights);
        assertEquals(2, actualInsights.size());
        verify(openAIInsightService, times(1)).generateInsightsFromConsultationNotes(consultationId);
    }
}