package com.example.doctorapp.controller;

import com.example.doctorapp.dto.AppointmentRequestDto;
import com.example.doctorapp.dto.AppointmentResponseDto;
import com.example.doctorapp.service.AppointmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/appointments")
@CrossOrigin(origins = "*")
public class AppointmentController {
    
    @Autowired
    private AppointmentService appointmentService;
    
    @PostMapping
    public ResponseEntity<AppointmentResponseDto> createAppointment(@RequestBody AppointmentRequestDto requestDto) {
        try {
            AppointmentResponseDto createdAppointment = appointmentService.createAppointment(requestDto);
            return new ResponseEntity<>(createdAppointment, HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<AppointmentResponseDto> rescheduleAppointment(
            @PathVariable Long id, 
            @RequestBody AppointmentRequestDto requestDto) {
        try {
            AppointmentResponseDto updatedAppointment = appointmentService.rescheduleAppointment(id, requestDto);
            return new ResponseEntity<>(updatedAppointment, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<AppointmentResponseDto> cancelAppointment(@PathVariable Long id) {
        try {
            AppointmentResponseDto cancelledAppointment = appointmentService.cancelAppointment(id);
            return new ResponseEntity<>(cancelledAppointment, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
    
    @GetMapping("/doctor/{doctorId}")
    public ResponseEntity<List<AppointmentResponseDto>> getDoctorAppointments(
            @PathVariable Long doctorId,
            @RequestParam LocalDateTime startDate,
            @RequestParam LocalDateTime endDate) {
        List<AppointmentResponseDto> appointments = appointmentService.getDoctorAppointments(doctorId, startDate, endDate);
        return new ResponseEntity<>(appointments, HttpStatus.OK);
    }
    
    @GetMapping("/patient/{patientId}")
    public ResponseEntity<List<AppointmentResponseDto>> getPatientAppointments(
            @PathVariable Long patientId,
            @RequestParam LocalDateTime startDate,
            @RequestParam LocalDateTime endDate) {
        List<AppointmentResponseDto> appointments = appointmentService.getPatientAppointments(patientId, startDate, endDate);
        return new ResponseEntity<>(appointments, HttpStatus.OK);
    }
    
    @GetMapping("/available-slots/{doctorId}")
    public ResponseEntity<List<AppointmentResponseDto>> getAvailableSlots(
            @PathVariable Long doctorId,
            @RequestParam LocalDateTime startDate,
            @RequestParam LocalDateTime endDate) {
        List<AppointmentResponseDto> availableSlots = appointmentService.getAvailableSlots(doctorId, startDate, endDate);
        return new ResponseEntity<>(availableSlots, HttpStatus.OK);
    }
}