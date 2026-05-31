package com.example.doctorapp.service.impl;

import com.example.doctorapp.dto.AppointmentRequestDto;
import com.example.doctorapp.dto.AppointmentResponseDto;
import com.example.doctorapp.model.Appointment;
import com.example.doctorapp.model.Schedule;
import com.example.doctorapp.repository.AppointmentRepository;
import com.example.doctorapp.repository.ScheduleRepository;
import com.example.doctorapp.service.AppointmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class AppointmentServiceImpl implements AppointmentService {
    
    @Autowired
    private AppointmentRepository appointmentRepository;
    
    @Autowired
    private ScheduleRepository scheduleRepository;
    
    @Override
    public AppointmentResponseDto createAppointment(AppointmentRequestDto requestDto) {
        // Find the doctor's schedule
        List<Schedule> schedules = scheduleRepository.findByDoctorIdAndIsActiveTrue(requestDto.getDoctorId());
        if (schedules.isEmpty()) {
            throw new RuntimeException("No active schedule found for this doctor");
        }
        
        // Validate that the requested slot matches the schedule duration and is within schedule bounds
        Schedule schedule = schedules.get(0); // For simplicity, we'll assume one schedule per doctor
        LocalDateTime startTime = requestDto.getSlotStartTime();
        LocalDateTime endTime = requestDto.getSlotEndTime();
        
        if (startTime.isBefore(schedule.getStartTime()) || endTime.isAfter(schedule.getEndTime())) {
            throw new RuntimeException("Appointment slot is outside of doctor's schedule");
        }
        
        if (startTime.isAfter(endTime) || startTime.equals(endTime)) {
            throw new RuntimeException("Invalid appointment time range");
        }
        
        // Check if slot is already taken
        List<Appointment> existingAppointments = appointmentRepository.findAppointmentsInSlot(
                schedule.getId(), startTime, endTime);
        
        if (!existingAppointments.isEmpty()) {
            throw new RuntimeException("Requested time slot is already booked");
        }
        
        // Create the new appointment
        Appointment appointment = new Appointment(
                requestDto.getPatientId(),
                requestDto.getDoctorId(),
                schedule.getId(),
                startTime,
                endTime
        );
        
        Appointment savedAppointment = appointmentRepository.save(appointment);
        
        return new AppointmentResponseDto(
                savedAppointment.getId(),
                savedAppointment.getPatientId(),
                savedAppointment.getDoctorId(),
                savedAppointment.getScheduleId(),
                savedAppointment.getSlotStartTime(),
                savedAppointment.getSlotEndTime(),
                savedAppointment.getStatus(),
                savedAppointment.getCreatedAt(),
                savedAppointment.getUpdatedAt()
        );
    }
    
    @Override
    public AppointmentResponseDto rescheduleAppointment(Long appointmentId, AppointmentRequestDto requestDto) {
        Optional<Appointment> appointmentOptional = appointmentRepository.findByIdAndStatus(appointmentId, "Scheduled");
        if (!appointmentOptional.isPresent()) {
            throw new RuntimeException("Appointment not found or not in scheduled state");
        }
        
        Appointment appointment = appointmentOptional.get();
        
        // Validate new time slot
        LocalDateTime startTime = requestDto.getSlotStartTime();
        LocalDateTime endTime = requestDto.getSlotEndTime();
        
        // Ensure the new slot is within the schedule bounds and valid
        Schedule schedule = scheduleRepository.findByIdAndIsActiveTrue(appointment.getScheduleId()).orElse(null);
        if (schedule == null) {
            throw new RuntimeException("Schedule not found for appointment");
        }
        
        if (startTime.isBefore(schedule.getStartTime()) || endTime.isAfter(schedule.getEndTime())) {
            throw new RuntimeException("New appointment slot is outside of doctor's schedule");
        }
        
        if (startTime.isAfter(endTime) || startTime.equals(endTime)) {
            throw new RuntimeException("Invalid appointment time range");
        }
        
        // Check if new slot is already taken
        List<Appointment> existingAppointments = appointmentRepository.findAppointmentsInSlot(
                appointment.getScheduleId(), startTime, endTime);
        
        // Filter out the current appointment
        existingAppointments = existingAppointments.stream()
                .filter(a -> !a.getId().equals(appointmentId))
                .collect(Collectors.toList());
        
        if (!existingAppointments.isEmpty()) {
            throw new RuntimeException("New time slot is already booked");
        }
        
        // Update the appointment time
        appointment.setSlotStartTime(startTime);
        appointment.setSlotEndTime(endTime);
        appointment.setUpdatedAt(LocalDateTime.now());
        
        Appointment updatedAppointment = appointmentRepository.save(appointment);
        
        return new AppointmentResponseDto(
                updatedAppointment.getId(),
                updatedAppointment.getPatientId(),
                updatedAppointment.getDoctorId(),
                updatedAppointment.getScheduleId(),
                updatedAppointment.getSlotStartTime(),
                updatedAppointment.getSlotEndTime(),
                updatedAppointment.getStatus(),
                updatedAppointment.getCreatedAt(),
                updatedAppointment.getUpdatedAt()
        );
    }
    
    @Override
    public AppointmentResponseDto cancelAppointment(Long appointmentId) {
        Optional<Appointment> appointmentOptional = appointmentRepository.findByIdAndStatus(appointmentId, "Scheduled");
        if (!appointmentOptional.isPresent()) {
            throw new RuntimeException("Appointment not found or not in scheduled state");
        }
        
        Appointment appointment = appointmentOptional.get();
        appointment.setStatus("Cancelled");
        appointment.setUpdatedAt(LocalDateTime.now());
        
        Appointment cancelledAppointment = appointmentRepository.save(appointment);
        
        return new AppointmentResponseDto(
                cancelledAppointment.getId(),
                cancelledAppointment.getPatientId(),
                cancelledAppointment.getDoctorId(),
                cancelledAppointment.getScheduleId(),
                cancelledAppointment.getSlotStartTime(),
                cancelledAppointment.getSlotEndTime(),
                cancelledAppointment.getStatus(),
                cancelledAppointment.getCreatedAt(),
                cancelledAppointment.getUpdatedAt()
        );
    }
    
    @Override
    public List<AppointmentResponseDto> getDoctorAppointments(Long doctorId, LocalDateTime startDate, LocalDateTime endDate) {
        List<Appointment> appointments = appointmentRepository.findDoctorAppointmentsInTimeRange(doctorId, startDate, endDate);
        return appointments.stream()
                .map(appointment -> new AppointmentResponseDto(
                        appointment.getId(),
                        appointment.getPatientId(),
                        appointment.getDoctorId(),
                        appointment.getScheduleId(),
                        appointment.getSlotStartTime(),
                        appointment.getSlotEndTime(),
                        appointment.getStatus(),
                        appointment.getCreatedAt(),
                        appointment.getUpdatedAt()
                )).collect(Collectors.toList());
    }
    
    @Override
    public List<AppointmentResponseDto> getPatientAppointments(Long patientId, LocalDateTime startDate, LocalDateTime endDate) {
        List<Appointment> appointments = appointmentRepository.findByPatientIdAndStatus(patientId, "Scheduled");
        return appointments.stream()
                .filter(appointment -> !appointment.getSlotStartTime().isBefore(startDate) && 
                                       !appointment.getSlotStartTime().isAfter(endDate))
                .map(appointment -> new AppointmentResponseDto(
                        appointment.getId(),
                        appointment.getPatientId(),
                        appointment.getDoctorId(),
                        appointment.getScheduleId(),
                        appointment.getSlotStartTime(),
                        appointment.getSlotEndTime(),
                        appointment.getStatus(),
                        appointment.getCreatedAt(),
                        appointment.getUpdatedAt()
                )).collect(Collectors.toList());
    }
    
    @Override
    public List<AppointmentResponseDto> getAvailableSlots(Long doctorId, LocalDateTime startDate, LocalDateTime endDate) {
        // This would normally return a list of slots that are free between the given dates
        // For now, let's return an empty list (this would need implementation based on actual needs)
        return new ArrayList<>();
    }
}