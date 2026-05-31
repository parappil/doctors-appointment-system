package com.doctorappointment.modulef.controller;

import com.doctorappointment.modulef.dto.*;
import com.doctorappointment.modulef.service.ConsultationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/consultations")
@CrossOrigin(origins = "*")
public class ConsultationController {

    @Autowired
    private ConsultationService consultationService;

    @PostMapping
    public ResponseEntity<ConsultationDto> createConsultation(@RequestBody ConsultationRequestDto consultationRequestDto) {
        ConsultationDto consultationDto = consultationService.createConsultation(consultationRequestDto);
        return new ResponseEntity<>(consultationDto, HttpStatus.CREATED);
    }

    @GetMapping("/appointment/{appointmentId}")
    public ResponseEntity<ConsultationDto> getConsultationByAppointmentId(@PathVariable Long appointmentId) {
        ConsultationDto consultationDto = consultationService.getConsultationByAppointmentId(appointmentId);
        if (consultationDto != null) {
            return new ResponseEntity<>(consultationDto, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @GetMapping
    public ResponseEntity<List<ConsultationDto>> getAllConsultations() {
        List<ConsultationDto> consultations = consultationService.getAllConsultations();
        return new ResponseEntity<>(consultations, HttpStatus.OK);
    }

    @GetMapping("/{consultationId}/insights")
    public ResponseEntity<List<AIInsightDto>> getAIInsightsByConsultationId(@PathVariable Long consultationId) {
        List<AIInsightDto> aiInsights = consultationService.getAIInsightsByConsultationId(consultationId);
        return new ResponseEntity<>(aiInsights, HttpStatus.OK);
    }

    @PostMapping("/{consultationId}/insights/generate")
    public ResponseEntity<List<AIInsightDto>> generateAIInsightsForConsultation(@PathVariable Long consultationId) {
        List<AIInsightDto> aiInsights = consultationService.generateAIInsightsForConsultation(consultationId);
        return new ResponseEntity<>(aiInsights, HttpStatus.OK);
    }
    
    @PostMapping("/{consultationId}/insights/generate-from-notes")
    public ResponseEntity<List<AIInsightDto>> generateAIInsightsFromConsultationNotes(@PathVariable Long consultationId) {
        List<AIInsightDto> aiInsights = consultationService.generateAIInsightsFromConsultationNotes(consultationId);
        return new ResponseEntity<>(aiInsights, HttpStatus.OK);
    }
}