package com.example.doctorapp.service;

import com.example.doctorapp.dto.AppointmentRequestDto;
import com.example.doctorapp.dto.AppointmentResponseDto;
import java.time.LocalDateTime;
import java.util.List;

public interface AppointmentService {
    AppointmentResponseDto createAppointment(AppointmentRequestDto requestDto);
    AppointmentResponseDto rescheduleAppointment(Long appointmentId, AppointmentRequestDto requestDto);
    AppointmentResponseDto cancelAppointment(Long appointmentId);
    List<AppointmentResponseDto> getDoctorAppointments(Long doctorId, LocalDateTime startDate, LocalDateTime endDate);
    List<AppointmentResponseDto> getPatientAppointments(Long patientId, LocalDateTime startDate, LocalDateTime endDate);
    List<AppointmentResponseDto> getAvailableSlots(Long doctorId, LocalDateTime startDate, LocalDateTime endDate);
}