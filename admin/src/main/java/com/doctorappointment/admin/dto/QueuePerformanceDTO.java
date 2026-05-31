package com.doctorappointment.admin.dto;

import java.time.LocalDateTime;

public class QueuePerformanceDTO {
    private long totalWaitingPatients;
    private double averageWaitTime;
    private double averageQueueSize;
    private int peakHour;
    private LocalDateTime periodStart;
    private LocalDateTime periodEnd;
    
    // Constructors
    public QueuePerformanceDTO() {}
    
    public QueuePerformanceDTO(long totalWaitingPatients, double averageWaitTime, double averageQueueSize, int peakHour, LocalDateTime periodStart, LocalDateTime periodEnd) {
        this.totalWaitingPatients = totalWaitingPatients;
        this.averageWaitTime = averageWaitTime;
        this.averageQueueSize = averageQueueSize;
        this.peakHour = peakHour;
        this.periodStart = periodStart;
        this.periodEnd = periodEnd;
    }
    
    // Getters and Setters
    public long getTotalWaitingPatients() {
        return totalWaitingPatients;
    }
    
    public void setTotalWaitingPatients(long totalWaitingPatients) {
        this.totalWaitingPatients = totalWaitingPatients;
    }
    
    public double getAverageWaitTime() {
        return averageWaitTime;
    }
    
    public void setAverageWaitTime(double averageWaitTime) {
        this.averageWaitTime = averageWaitTime;
    }
    
    public double getAverageQueueSize() {
        return averageQueueSize;
    }
    
    public void setAverageQueueSize(double averageQueueSize) {
        this.averageQueueSize = averageQueueSize;
    }
    
    public int getPeakHour() {
        return peakHour;
    }
    
    public void setPeakHour(int peakHour) {
        this.peakHour = peakHour;
    }
    
    public LocalDateTime getPeriodStart() {
        return periodStart;
    }
    
    public void setPeriodStart(LocalDateTime periodStart) {
        this.periodStart = periodStart;
    }
    
    public LocalDateTime getPeriodEnd() {
        return periodEnd;
    }
    
    public void setPeriodEnd(LocalDateTime periodEnd) {
        this.periodEnd = periodEnd;
    }
}