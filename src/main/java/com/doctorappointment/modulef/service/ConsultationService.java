package com.doctorappointment.modulef.service;

import com.doctorappointment.modulef.dto.ConsultationDto;
import com.doctorappointment.modulef.dto.ConsultationRequestDto;
import com.doctorappointment.modulef.dto.AIInsightDto;
import java.util.List;

public interface ConsultationService {
    ConsultationDto createConsultation(ConsultationRequestDto consultationRequestDto);
    ConsultationDto getConsultationByAppointmentId(Long appointmentId);
    List<ConsultationDto> getAllConsultations();
    List<AIInsightDto> getAIInsightsByConsultationId(Long consultationId);
    List<AIInsightDto> generateAIInsightsForConsultation(Long consultationId);
    List<AIInsightDto> generateAIInsightsFromConsultationNotes(Long consultationId);
}