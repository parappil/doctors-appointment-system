package com.doctorappointment.admin.controller;

import com.doctorappointment.admin.dto.AIInsightDTO;
import com.doctorappointment.admin.service.AIInsightService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/ai-insights")
public class AIInsightController {
    
    @Autowired
    private AIInsightService aiInsightService;
    
    @GetMapping
    public ResponseEntity<List<AIInsightDTO>> getAllAIInsights() {
        List<AIInsightDTO> aiInsights = aiInsightService.getAllAIInsights();
        return ResponseEntity.ok(aiInsights);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<AIInsightDTO> getAIInsightById(@PathVariable Long id) {
        return aiInsightService.getAIInsightById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    
    @PostMapping
    public ResponseEntity<AIInsightDTO> createAIInsight(@RequestBody AIInsightDTO aiInsightDTO) {
        AIInsightDTO createdAIInsight = aiInsightService.createAIInsight(aiInsightDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdAIInsight);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<AIInsightDTO> updateAIInsight(@PathVariable Long id, @RequestBody AIInsightDTO aiInsightDTO) {
        try {
            AIInsightDTO updatedAIInsight = aiInsightService.updateAIInsight(id, aiInsightDTO);
            return ResponseEntity.ok(updatedAIInsight);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAIInsight(@PathVariable Long id) {
        aiInsightService.deleteAIInsight(id);
        return ResponseEntity.noContent().build();
    }
    
    @GetMapping("/active")
    public ResponseEntity<List<AIInsightDTO>> getActiveAIInsights() {
        List<AIInsightDTO> aiInsights = aiInsightService.getActiveAIInsights();
        return ResponseEntity.ok(aiInsights);
    }
    
    @GetMapping("/category/{category}")
    public ResponseEntity<List<AIInsightDTO>> getAIInsightsByCategory(@PathVariable String category) {
        List<AIInsightDTO> aiInsights = aiInsightService.getAIInsightsByCategory(category);
        return ResponseEntity.ok(aiInsights);
    }
}