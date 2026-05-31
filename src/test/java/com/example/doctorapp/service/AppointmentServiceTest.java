package com.example.doctorapp.service;

import com.example.doctorapp.dto.AppointmentRequestDto;
import com.example.doctorapp.dto.AppointmentResponseDto;
import com.example.doctorapp.model.Appointment;
import com.example.doctorapp.model.Schedule;
import com.example.doctorapp.repository.AppointmentRepository;
import com.example.doctorapp.repository.ScheduleRepository;
import com.example.doctorapp.service.impl.AppointmentServiceImpl;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class AppointmentServiceTest {
    
    @Mock
    private AppointmentRepository appointmentRepository;
    
    @Mock
    private ScheduleRepository scheduleRepository;
    
    @InjectMocks
    private AppointmentServiceImpl appointmentService;
    
    @Test
    public void testCreateAppointment() {
        // Given
        AppointmentRequestDto requestDto = new AppointmentRequestDto();
        requestDto.setPatientId(1L);
        requestDto.setDoctorId(1L);
        requestDto.setSlotStartTime(LocalDateTime.now());
        requestDto.setSlotEndTime(LocalDateTime.now().plusHours(1));
        
        Schedule schedule = new Schedule();
        schedule.setId(1L);
        schedule.setDoctorId(1L);
        schedule.setStartTime(LocalDateTime.now().minusHours(1));
        schedule.setEndTime(LocalDateTime.now().plusHours(2));
        schedule.setSlotDuration(30);
        
        Appointment appointment = new Appointment();
        appointment.setId(1L);
        appointment.setPatientId(1L);
        appointment.setDoctorId(1L);
        appointment.setScheduleId(1L);
        appointment.setSlotStartTime(requestDto.getSlotStartTime());
        appointment.setSlotEndTime(requestDto.getSlotEndTime());
        appointment.setStatus("Scheduled");
        
        when(scheduleRepository.findByDoctorIdAndIsActiveTrue(1L)).thenReturn(Arrays.asList(schedule));
        when(appointmentRepository.findAppointmentsInSlot(any(Long.class), any(LocalDateTime.class), any(LocalDateTime.class)))
                .thenReturn(Arrays.asList());
        when(appointmentRepository.save(any(Appointment.class))).thenReturn(appointment);
        
        // When
        AppointmentResponseDto result = appointmentService.createAppointment(requestDto);
        
        // Then
        assertNotNull(result);
        assertEquals(1L, result.getId());
        verify(scheduleRepository, times(1)).findByDoctorIdAndIsActiveTrue(1L);
        verify(appointmentRepository, times(1)).findAppointmentsInSlot(any(Long.class), any(LocalDateTime.class), any(LocalDateTime.class));
        verify(appointmentRepository, times(1)).save(any(Appointment.class));
    }
    
    @Test
    public void testCancelAppointment() {
        // Given
        Appointment appointment = new Appointment();
        appointment.setId(1L);
        appointment.setPatientId(1L);
        appointment.setDoctorId(1L);
        appointment.setScheduleId(1L);
        appointment.setSlotStartTime(LocalDateTime.now());
        appointment.setSlotEndTime(LocalDateTime.now().plusHours(1));
        appointment.setStatus("Scheduled");
        
        when(appointmentRepository.findByIdAndStatus(1L, "Scheduled")).thenReturn(Optional.of(appointment));
        when(appointmentRepository.save(any(Appointment.class))).thenReturn(appointment);
        
        // When
        AppointmentResponseDto result = appointmentService.cancelAppointment(1L);
        
        // Then
        assertNotNull(result);
        assertEquals("Cancelled", result.getStatus());
        verify(appointmentRepository, times(1)).findByIdAndStatus(1L, "Scheduled");
        verify(appointmentRepository, times(1)).save(any(Appointment.class));
    }
}