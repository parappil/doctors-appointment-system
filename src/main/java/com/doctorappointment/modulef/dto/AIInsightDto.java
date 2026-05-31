package com.doctorappointment.modulef.dto;

import java.time.LocalDateTime;

public class AIInsightDto {
    private Long id;
    private Long consultationId;
    private String insightText;
    private String insightType;
    private Double confidenceScore;
    private LocalDateTime createdAt;

    // Constructors
    public AIInsightDto() {}

    public AIInsightDto(Long id, Long consultationId, String insightText, String insightType, 
                       Double confidenceScore, LocalDateTime createdAt) {
        this.id = id;
        this.consultationId = consultationId;
        this.insightText = insightText;
        this.insightType = insightType;
        this.confidenceScore = confidenceScore;
        this.createdAt = createdAt;
    }

    // Getters and setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getConsultationId() {
        return consultationId;
    }

    public void setConsultationId(Long consultationId) {
        this.consultationId = consultationId;
    }

    public String getInsightText() {
        return insightText;
    }

    public void setInsightText(String insightText) {
        this.insightText = insightText;
    }

    public String getInsightType() {
        return insightType;
    }

    public void setInsightType(String insightType) {
        this.insightType = insightType;
    }

    public Double getConfidenceScore() {
        return confidenceScore;
    }

    public void setConfidenceScore(Double confidenceScore) {
        this.confidenceScore = confidenceScore;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}