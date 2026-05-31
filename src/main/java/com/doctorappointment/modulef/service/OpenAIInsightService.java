package com.doctorappointment.modulef.service;

import com.doctorappointment.modulef.dto.AIInsightDto;
import java.util.List;

public interface OpenAIInsightService {
    List<AIInsightDto> generateInsightsFromConsultationNotes(Long consultationId);
}