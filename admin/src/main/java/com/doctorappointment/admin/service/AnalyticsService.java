package com.doctorappointment.admin.service;

import com.doctorappointment.admin.dto.AnalyticsDashboardDTO;
import com.doctorappointment.admin.dto.AppointmentStatisticsDTO;
import com.doctorappointment.admin.dto.QueuePerformanceDTO;
import java.time.LocalDateTime;

public interface AnalyticsService {
    AnalyticsDashboardDTO getAnalyticsDashboard();
    AppointmentStatisticsDTO getAppointmentStatisticsForDoctor(Long doctorId);
    AppointmentStatisticsDTO getAppointmentStatisticsForClinic(Long clinicId);
    QueuePerformanceDTO getQueuePerformance();
    long getTotalAppointments();
    long getTotalDoctors();
    long getTotalPatients();
    long getTotalClinics();
    long getTotalAIInsights();
}