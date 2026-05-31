package com.doctorappointment.queue.controller;

import com.doctorappointment.queue.model.QueueToken;
import com.doctorappointment.queue.model.QueueStatus;
import com.doctorappointment.queue.service.QueueService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/queue")
@CrossOrigin(origins = "*")
public class QueueController {
    
    @Autowired
    private QueueService queueService;
    
    @PostMapping("/walk-ins")
    public ResponseEntity<QueueToken> registerWalkIn(@RequestBody QueueToken queueToken) {
        QueueToken savedToken = queueService.registerWalkIn(queueToken);
        return ResponseEntity.ok(savedToken);
    }
    
    @GetMapping("/queue")
    public ResponseEntity<List<QueueToken>> getCurrentQueue(
            @RequestParam Long clinicId,
            @RequestParam Long doctorId,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime appointmentDate) {
        List<QueueToken> queue = queueService.getCurrentQueue(clinicId, doctorId, appointmentDate);
        return ResponseEntity.ok(queue);
    }
    
    @PutMapping("/tokens/{tokenId}/status")
    public ResponseEntity<QueueToken> updateTokenStatus(
            @PathVariable Long tokenId,
            @RequestParam QueueStatus status) {
        QueueToken updatedToken = queueService.updateTokenStatus(tokenId, status);
        return ResponseEntity.ok(updatedToken);
    }
    
    @GetMapping("/queue/{clinicId}/{doctorId}/{date}")
    public ResponseEntity<List<QueueToken>> getQueueForDoctorClinicDay(
            @PathVariable Long clinicId,
            @PathVariable Long doctorId,
            @PathVariable @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime date) {
        List<QueueToken> queue = queueService.getQueueForDoctorClinicDay(doctorId, clinicId, date);
        return ResponseEntity.ok(queue);
    }
}