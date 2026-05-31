package com.doctorappointment.admin.service;

import com.doctorappointment.admin.dto.AIInsightDTO;
import com.doctorappointment.admin.model.AIInsight;
import java.util.List;
import java.util.Optional;

public interface AIInsightService {
    List<AIInsightDTO> getAllAIInsights();
    Optional<AIInsightDTO> getAIInsightById(Long id);
    AIInsightDTO createAIInsight(AIInsightDTO aiInsightDTO);
    AIInsightDTO updateAIInsight(Long id, AIInsightDTO aiInsightDTO);
    void deleteAIInsight(Long id);
    List<AIInsightDTO> getActiveAIInsights();
    List<AIInsightDTO> getAIInsightsByCategory(String category);
}