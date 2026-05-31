package com.doctorappointment.modulef.service.impl;

import com.doctorappointment.modulef.dto.*;
import com.doctorappointment.modulef.entity.Consultation;
import com.doctorappointment.modulef.entity.AIInsight;
import com.doctorappointment.modulef.repository.ConsultationRepository;
import com.doctorappointment.modulef.repository.AIInsightRepository;
import com.doctorappointment.modulef.service.ConsultationService;
import com.doctorappointment.modulef.service.AIInsightService;
import com.doctorappointment.modulef.service.OpenAIInsightService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class ConsultationServiceImpl implements ConsultationService {

    @Autowired
    private ConsultationRepository consultationRepository;

    @Autowired
    private AIInsightRepository aiInsightRepository;

    @Autowired
    private AIInsightService aiInsightService;

    @Autowired
    private OpenAIInsightService openAIInsightService;

    @Override
    public ConsultationDto createConsultation(ConsultationRequestDto consultationRequestDto) {
        Consultation consultation = new Consultation(
                consultationRequestDto.getAppointmentId(),
                consultationRequestDto.getDiagnosis(),
                consultationRequestDto.getNotes(),
                consultationRequestDto.getTreatment()
        );

        Consultation savedConsultation = consultationRepository.save(consultation);
        return convertToDto(savedConsultation);
    }

    @Override
    public ConsultationDto getConsultationByAppointmentId(Long appointmentId) {
        Optional<Consultation> consultation = consultationRepository.findByAppointmentId(appointmentId);
        return consultation.map(this::convertToDto).orElse(null);
    }

    @Override
    public List<ConsultationDto> getAllConsultations() {
        List<Consultation> consultations = consultationRepository.findAll();
        List<ConsultationDto> consultationDtos = new ArrayList<>();
        for (Consultation consultation : consultations) {
            consultationDtos.add(convertToDto(consultation));
        }
        return consultationDtos;
    }

    @Override
    public List<AIInsightDto> getAIInsightsByConsultationId(Long consultationId) {
        List<AIInsight> aiInsights = aiInsightRepository.findByConsultationId(consultationId);
        List<AIInsightDto> aiInsightDtos = new ArrayList<>();
        for (AIInsight aiInsight : aiInsights) {
            aiInsightDtos.add(convertToAIInsightDto(aiInsight));
        }
        return aiInsightDtos;
    }

    @Override
    public List<AIInsightDto> generateAIInsightsForConsultation(Long consultationId) {
        // Get the consultation
        Optional<Consultation> consultationOpt = consultationRepository.findById(consultationId);
        if (consultationOpt.isEmpty()) {
            return new ArrayList<>();
        }

        Consultation consultation = consultationOpt.get();

        // Generate insights based on consultation notes and diagnosis
        String combinedText = consultation.getDiagnosis() + " " + consultation.getNotes() + " " + consultation.getTreatment();
        
        // For demonstration, generate different types of insights
        List<String> generalInsights = aiInsightService.generateInsights(combinedText, "general");
        List<String> treatmentInsights = aiInsightService.generateInsights(combinedText, "treatment");
        List<String> diagnosisInsights = aiInsightService.generateInsights(combinedText, "diagnosis");

        // Create AI insight entities
        List<AIInsightDto> aiInsightDtos = new ArrayList<>();

        // Save general insights
        for (String insightText : generalInsights) {
            AIInsight aiInsight = new AIInsight(consultationId, insightText, "GENERAL", 0.8);
            AIInsight savedInsight = aiInsightRepository.save(aiInsight);
            aiInsightDtos.add(convertToAIInsightDto(savedInsight));
        }

        // Save treatment insights
        for (String insightText : treatmentInsights) {
            AIInsight aiInsight = new AIInsight(consultationId, insightText, "TREATMENT", 0.7);
            AIInsight savedInsight = aiInsightRepository.save(aiInsight);
            aiInsightDtos.add(convertToAIInsightDto(savedInsight));
        }

        // Save diagnosis insights
        for (String insightText : diagnosisInsights) {
            AIInsight aiInsight = new AIInsight(consultationId, insightText, "DIAGNOSIS", 0.9);
            AIInsight savedInsight = aiInsightRepository.save(aiInsight);
            aiInsightDtos.add(convertToAIInsightDto(savedInsight));
        }

        return aiInsightDtos;
    }

    @Override
    public List<AIInsightDto> generateAIInsightsFromConsultationNotes(Long consultationId) {
        return openAIInsightService.generateInsightsFromConsultationNotes(consultationId);
    }

    private ConsultationDto convertToDto(Consultation consultation) {
        return new ConsultationDto(
                consultation.getId(),
                consultation.getAppointmentId(),
                consultation.getDiagnosis(),
                consultation.getNotes(),
                consultation.getTreatment(),
                consultation.getCreatedAt(),
                consultation.getUpdatedAt()
        );
    }

    private AIInsightDto convertToAIInsightDto(AIInsight aiInsight) {
        return new AIInsightDto(
                aiInsight.getId(),
                aiInsight.getConsultationId(),
                aiInsight.getInsightText(),
                aiInsight.getInsightType(),
                aiInsight.getConfidenceScore(),
                aiInsight.getCreatedAt()
        );
    }
}