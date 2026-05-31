package com.doctorappointment.admin.dto;

public class AnalyticsDashboardDTO {
    private AppointmentStatisticsDTO appointmentStatistics;
    private QueuePerformanceDTO queuePerformance;
    private long totalAIInsights;
    
    // Constructors
    public AnalyticsDashboardDTO() {}
    
    public AnalyticsDashboardDTO(AppointmentStatisticsDTO appointmentStatistics, QueuePerformanceDTO queuePerformance, long totalAIInsights) {
        this.appointmentStatistics = appointmentStatistics;
        this.queuePerformance = queuePerformance;
        this.totalAIInsights = totalAIInsights;
    }
    
    // Getters and Setters
    public AppointmentStatisticsDTO getAppointmentStatistics() {
        return appointmentStatistics;
    }
    
    public void setAppointmentStatistics(AppointmentStatisticsDTO appointmentStatistics) {
        this.appointmentStatistics = appointmentStatistics;
    }
    
    public QueuePerformanceDTO getQueuePerformance() {
        return queuePerformance;
    }
    
    public void setQueuePerformance(QueuePerformanceDTO queuePerformance) {
        this.queuePerformance = queuePerformance;
    }
    
    public long getTotalAIInsights() {
        return totalAIInsights;
    }
    
    public void setTotalAIInsights(long totalAIInsights) {
        this.totalAIInsights = totalAIInsights;
    }
}