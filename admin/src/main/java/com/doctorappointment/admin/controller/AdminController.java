package com.doctorappointment.admin.controller;

import com.doctorappointment.admin.dto.AnalyticsDashboardDTO;
import com.doctorappointment.admin.service.AnalyticsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/admin")
public class AdminController {
    
    @Autowired
    private AnalyticsService analyticsService;
    
    @GetMapping("/dashboard")
    public ResponseEntity<AnalyticsDashboardDTO> getDashboard() {
        AnalyticsDashboardDTO dashboard = analyticsService.getAnalyticsDashboard();
        return ResponseEntity.ok(dashboard);
    }
}