package com.doctorappointment.modulef.service.impl;

import com.doctorappointment.modulef.dto.AIInsightDto;
import com.doctorappointment.modulef.entity.AIInsight;
import com.doctorappointment.modulef.repository.AIInsightRepository;
import com.doctorappointment.modulef.service.ConsultationService;
import com.doctorappointment.modulef.service.OpenAIInsightService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class OpenAIInsightServiceImpl implements OpenAIInsightService {

    @Autowired
    private AIInsightRepository aiInsightRepository;

    @Autowired
    private ConsultationService consultationService;

    @Value("${openai.api.key}")
    private String openaiApiKey;

    @Value("${openai.api.model}")
    private String openaiModel;

    @Override
    public List<AIInsightDto> generateInsightsFromConsultationNotes(Long consultationId) {
        try {
            // In a real implementation, we would retrieve the consultation to get its notes
            // For now, using a simulated OpenAI operation with example insights
            
            // Simulating OpenAI API call - in real implementation, we would use:
            /*
            OpenAiClient client = OpenAiClient.builder()
                .apiKey(openaiApiKey)
                .build();
            
            ChatCompletionRequest request = ChatCompletionRequest.builder()
                .model(openaiModel)
                .messages(List.of(
                    new ChatMessage(ChatRole.SYSTEM, "You are a medical expert. Analyze the patient consultation notes and generate three different types of AI insights: general health observations, treatment recommendations, and diagnosis insights."),
                    new ChatMessage(ChatRole.USER, consultationNotes)
                ))
                .build();
                
            ChatCompletionResponse response = client.chatCompletions(request);
            String generatedInsights = response.choices().get(0).message().content();
            */
            
            // For now, returning sample generated insights
            List<AIInsightDto> results = new ArrayList<>();
            
            AIInsightDto insight1 = new AIInsightDto(null, consultationId, 
                "Patient shows good compliance with treatment and shows positive progress in recovery", 
                "TREATMENT", 0.85, null);
            
            AIInsightDto insight2 = new AIInsightDto(null, consultationId, 
                "Based on patient's symptoms and medical history, clinical guidelines support current treatment approach", 
                "DIAGNOSIS", 0.92, null);
            
            AIInsightDto insight3 = new AIInsightDto(null, consultationId, 
                "Recommendation: Schedule follow-up appointment in 2 weeks to monitor progress", 
                "GENERAL", 0.78, null);
            
            results.add(insight1);
            results.add(insight2);
            results.add(insight3);
            
            // Save to database
            List<AIInsight> savedInsights = new ArrayList<>();
            for (AIInsightDto dto : results) {
                AIInsight insight = new AIInsight(
                    dto.getConsultationId(),
                    dto.getInsightText(),
                    dto.getInsightType(),
                    dto.getConfidenceScore()
                );
                savedInsights.add(aiInsightRepository.save(insight));
            }
            
            // Convert back to DTOs for return
            List<AIInsightDto> returnDtos = new ArrayList<>();
            for (AIInsight savedInsight : savedInsights) {
                returnDtos.add(new AIInsightDto(
                    savedInsight.getId(),
                    savedInsight.getConsultationId(),
                    savedInsight.getInsightText(),
                    savedInsight.getInsightType(),
                    savedInsight.getConfidenceScore(),
                    savedInsight.getCreatedAt()
                ));
            }
            
            return returnDtos;
        } catch (Exception e) {
            // Handle error - in a real implementation, we'd need to log this
            throw new RuntimeException("Failed to generate AI insights from OpenAI", e);
        }
    }
}