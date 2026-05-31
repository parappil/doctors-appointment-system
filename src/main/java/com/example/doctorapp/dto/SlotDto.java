package com.example.doctorapp.dto;

import java.time.LocalDateTime;

public class SlotDto {
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private Boolean isAvailable;

    // Constructors
    public SlotDto() {}

    public SlotDto(LocalDateTime startTime, LocalDateTime endTime, Boolean isAvailable) {
        this.startTime = startTime;
        this.endTime = endTime;
        this.isAvailable = isAvailable;
    }

    // Getters and setters
    public LocalDateTime getStartTime() {
        return startTime;
    }

    public void setStartTime(LocalDateTime startTime) {
        this.startTime = startTime;
    }

    public LocalDateTime getEndTime() {
        return endTime;
    }

    public void setEndTime(LocalDateTime endTime) {
        this.endTime = endTime;
    }

    public Boolean getAvailable() {
        return isAvailable;
    }

    public void setAvailable(Boolean available) {
        isAvailable = available;
    }
}