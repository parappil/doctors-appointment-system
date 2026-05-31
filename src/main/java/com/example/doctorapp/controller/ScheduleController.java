package com.example.doctorapp.controller;

import com.example.doctorapp.dto.ScheduleDto;
import com.example.doctorapp.service.ScheduleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/schedules")
@CrossOrigin(origins = "*")
public class ScheduleController {
    
    @Autowired
    private ScheduleService scheduleService;
    
    @PostMapping
    public ResponseEntity<ScheduleDto> createSchedule(@RequestBody ScheduleDto scheduleDto) {
        ScheduleDto createdSchedule = scheduleService.createSchedule(scheduleDto);
        return new ResponseEntity<>(createdSchedule, HttpStatus.CREATED);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<ScheduleDto> getSchedule(@PathVariable Long id) {
        ScheduleDto schedule = scheduleService.getSchedule(id);
        if (schedule != null) {
            return new ResponseEntity<>(schedule, HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
    
    @GetMapping("/doctor/{doctorId}")
    public ResponseEntity<List<ScheduleDto>> getDoctorSchedules(@PathVariable Long doctorId) {
        List<ScheduleDto> schedules = scheduleService.getDoctorSchedules(doctorId);
        return new ResponseEntity<>(schedules, HttpStatus.OK);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<ScheduleDto> updateSchedule(@PathVariable Long id, @RequestBody ScheduleDto scheduleDto) {
        ScheduleDto updatedSchedule = scheduleService.updateSchedule(id, scheduleDto);
        if (updatedSchedule != null) {
            return new ResponseEntity<>(updatedSchedule, HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSchedule(@PathVariable Long id) {
        scheduleService.deleteSchedule(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
    
    @GetMapping("/generate-slots/{doctorId}")
    public ResponseEntity<List<ScheduleDto>> generateAvailableSlots(
            @PathVariable Long doctorId,
            @RequestParam LocalDateTime startDate,
            @RequestParam LocalDateTime endDate) {
        List<ScheduleDto> availableSlots = scheduleService.generateAvailableSlots(doctorId, startDate, endDate);
        return new ResponseEntity<>(availableSlots, HttpStatus.OK);
    }
}