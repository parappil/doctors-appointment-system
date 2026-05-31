package com.doctorappointment.modulef.service.impl;

import com.doctorappointment.modulef.dto.AIInsightDto;
import com.doctorappointment.modulef.entity.AIInsight;
import com.doctorappointment.modulef.repository.AIInsightRepository;
import com.doctorappointment.modulef.service.ConsultationService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class OpenAIInsightServiceImplTest {

    @Mock
    private AIInsightRepository aiInsightRepository;

    @Mock
    private ConsultationService consultationService;

    @InjectMocks
    private OpenAIInsightServiceImpl openAIInsightService;

    @BeforeEach
    void setUp() {
        // Mocking the dependencies
    }

    @Test
    void generateInsightsFromConsultationNotes_ShouldReturnGeneratedInsights() {
        // Arrange
        Long consultationId = 1L;
        List<AIInsightDto> expectedInsights = new ArrayList<>();
        expectedInsights.add(new AIInsightDto(null, consultationId, "Test insight 1", "TREATMENT", 0.85, null));
        expectedInsights.add(new AIInsightDto(null, consultationId, "Test insight 2", "DIAGNOSIS", 0.92, null));

        // Act
        List<AIInsightDto> actualInsights = openAIInsightService.generateInsightsFromConsultationNotes(consultationId);

        // Assert
        assertNotNull(actualInsights);
        assertFalse(actualInsights.isEmpty());
        assertEquals(3, actualInsights.size());
    }
}