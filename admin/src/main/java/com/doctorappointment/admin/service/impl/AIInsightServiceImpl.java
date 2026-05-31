package com.doctorappointment.admin.service.impl;

import com.doctorappointment.admin.dto.AIInsightDTO;
import com.doctorappointment.admin.model.AIInsight;
import com.doctorappointment.admin.repository.AIInsightRepository;
import com.doctorappointment.admin.service.AIInsightService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class AIInsightServiceImpl implements AIInsightService {
    
    @Autowired
    private AIInsightRepository aiInsightRepository;
    
    @Override
    public List<AIInsightDTO> getAllAIInsights() {
        return aiInsightRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    @Override
    public Optional<AIInsightDTO> getAIInsightById(Long id) {
        return aiInsightRepository.findById(id).map(this::convertToDTO);
    }
    
    @Override
    public AIInsightDTO createAIInsight(AIInsightDTO aiInsightDTO) {
        AIInsight aiInsight = convertToEntity(aiInsightDTO);
        AIInsight savedAIInsight = aiInsightRepository.save(aiInsight);
        return convertToDTO(savedAIInsight);
    }
    
    @Override
    public AIInsightDTO updateAIInsight(Long id, AIInsightDTO aiInsightDTO) {
        AIInsight existingAIInsight = aiInsightRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("AI Insight not found with id: " + id));
        
        existingAIInsight.setTitle(aiInsightDTO.getTitle());
        existingAIInsight.setDescription(aiInsightDTO.getDescription());
        existingAIInsight.setRecommendation(aiInsightDTO.getRecommendation());
        existingAIInsight.setCategory(aiInsightDTO.getCategory());
        existingAIInsight.setConfidenceScore(aiInsightDTO.getConfidenceScore());
        existingAIInsight.setIsActive(aiInsightDTO.getIsActive());
        
        AIInsight updatedAIInsight = aiInsightRepository.save(existingAIInsight);
        return convertToDTO(updatedAIInsight);
    }
    
    @Override
    public void deleteAIInsight(Long id) {
        aiInsightRepository.deleteById(id);
    }
    
    @Override
    public List<AIInsightDTO> getActiveAIInsights() {
        return aiInsightRepository.findAll().stream()
                .filter(aiInsight -> aiInsight.getIsActive())
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    @Override
    public List<AIInsightDTO> getAIInsightsByCategory(String category) {
        return aiInsightRepository.findAll().stream()
                .filter(aiInsight -> aiInsight.getCategory() != null && 
                        aiInsight.getCategory().equalsIgnoreCase(category))
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    private AIInsightDTO convertToDTO(AIInsight aiInsight) {
        return new AIInsightDTO(
                aiInsight.getId(),
                aiInsight.getTitle(),
                aiInsight.getDescription(),
                aiInsight.getRecommendation(),
                aiInsight.getCategory(),
                aiInsight.getConfidenceScore(),
                aiInsight.getGeneratedAt(),
                aiInsight.getIsActive(),
                aiInsight.getCreatedAt(),
                aiInsight.getUpdatedAt()
        );
    }
    
    private AIInsight convertToEntity(AIInsightDTO aiInsightDTO) {
        AIInsight aiInsight = new AIInsight();
        aiInsight.setTitle(aiInsightDTO.getTitle());
        aiInsight.setDescription(aiInsightDTO.getDescription());
        aiInsight.setRecommendation(aiInsightDTO.getRecommendation());
        aiInsight.setCategory(aiInsightDTO.getCategory());
        aiInsight.setConfidenceScore(aiInsightDTO.getConfidenceScore());
        aiInsight.setIsActive(aiInsightDTO.getIsActive());
        return aiInsight;
    }
}