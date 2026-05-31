package com.doctorappointment.modulef.service.impl;

import com.doctorappointment.modulef.service.AIInsightService;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class AIInsightServiceImplTest {

    private final AIInsightService aiInsightService = new AIInsightServiceImpl();

    @Test
    void generateInsights_WithGeneralType_ShouldReturnGeneralInsights() {
        // Arrange
        String inputText = "Patient has been following treatment plan";
        String insightType = "general";

        // Act
        List<String> insights = aiInsightService.generateInsights(inputText, insightType);

        // Assert
        assertNotNull(insights);
        assertFalse(insights.isEmpty());
        assertEquals(3, insights.size());
    }

    @Test
    void generateInsights_WithTreatmentType_ShouldReturnTreatmentInsights() {
        // Arrange
        String inputText = "Patient has been following treatment plan";
        String insightType = "treatment";

        // Act
        List<String> insights = aiInsightService.generateInsights(inputText, insightType);

        // Assert
        assertNotNull(insights);
        assertFalse(insights.isEmpty());
        assertEquals(3, insights.size());
    }

    @Test
    void generateInsights_WithDiagnosisType_ShouldReturnDiagnosisInsights() {
        // Arrange
        String inputText = "Patient has been following treatment plan";
        String insightType = "diagnosis";

        // Act
        List<String> insights = aiInsightService.generateInsights(inputText, insightType);

        // Assert
        assertNotNull(insights);
        assertFalse(insights.isEmpty());
        assertEquals(3, insights.size());
    }

    @Test
    void generateInsights_WithUnknownType_ShouldReturnDefaultInsights() {
        // Arrange
        String inputText = "Patient has been following treatment plan";
        String insightType = "unknown";

        // Act
        List<String> insights = aiInsightService.generateInsights(inputText, insightType);

        // Assert
        assertNotNull(insights);
        assertFalse(insights.isEmpty());
        assertEquals(1, insights.size());
    }
}