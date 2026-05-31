package com.doctorappointment.admin.service.impl;

import com.doctorappointment.admin.dto.AppointmentDTO;
import com.doctorappointment.admin.model.Appointment;
import com.doctorappointment.admin.model.Doctor;
import com.doctorappointment.admin.model.Clinic;
import com.doctorappointment.admin.repository.AppointmentRepository;
import com.doctorappointment.admin.service.AppointmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class AppointmentServiceImpl implements AppointmentService {
    
    @Autowired
    private AppointmentRepository appointmentRepository;
    
    @Override
    public List<AppointmentDTO> getAllAppointments() {
        return appointmentRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    @Override
    public Optional<AppointmentDTO> getAppointmentById(Long id) {
        return appointmentRepository.findById(id).map(this::convertToDTO);
    }
    
    @Override
    public AppointmentDTO createAppointment(AppointmentDTO appointmentDTO) {
        Appointment appointment = convertToEntity(appointmentDTO);
        Appointment savedAppointment = appointmentRepository.save(appointment);
        return convertToDTO(savedAppointment);
    }
    
    @Override
    public AppointmentDTO updateAppointment(Long id, AppointmentDTO appointmentDTO) {
        Appointment existingAppointment = appointmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Appointment not found with id: " + id));
        
        existingAppointment.setPatientName(appointmentDTO.getPatientName());
        existingAppointment.setPatientEmail(appointmentDTO.getPatientEmail());
        existingAppointment.setPatientPhone(appointmentDTO.getPatientPhone());
        // Note: For doctor and clinic, we would normally use their IDs but for simplicity we're setting them as null
        existingAppointment.setAppointmentDate(appointmentDTO.getAppointmentDate());
        existingAppointment.setStatus(appointmentDTO.getStatus());
        existingAppointment.setDurationMinutes(appointmentDTO.getDurationMinutes());
        existingAppointment.setNotes(appointmentDTO.getNotes());
        
        Appointment updatedAppointment = appointmentRepository.save(existingAppointment);
        return convertToDTO(updatedAppointment);
    }
    
    @Override
    public void deleteAppointment(Long id) {
        appointmentRepository.deleteById(id);
    }
    
    @Override
    public List<AppointmentDTO> getAppointmentsByDoctor(Doctor doctor) {
        return appointmentRepository.findByDoctor(doctor).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    @Override
    public List<AppointmentDTO> getAppointmentsByClinic(Clinic clinic) {
        return appointmentRepository.findByClinic(clinic).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    @Override
    public List<AppointmentDTO> getAppointmentsByDateRange(LocalDateTime startDate, LocalDateTime endDate) {
        return appointmentRepository.findByAppointmentDateBetween(startDate, endDate).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    @Override
    public List<AppointmentDTO> getCompletedAppointmentsByDateRange(LocalDateTime startDate, LocalDateTime endDate) {
        return appointmentRepository.findByDateRangeAndStatus(startDate, endDate).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    @Override
    public List<AppointmentDTO> getAppointmentsByDoctorAndDateRange(Doctor doctor, LocalDateTime startDate, LocalDateTime endDate) {
        return appointmentRepository.findByDoctorAndAppointmentDateBetween(doctor, startDate, endDate).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    private AppointmentDTO convertToDTO(Appointment appointment) {
        return new AppointmentDTO(
                appointment.getId(),
                appointment.getPatientName(),
                appointment.getPatientEmail(),
                appointment.getPatientPhone(),
                appointment.getDoctor() != null ? appointment.getDoctor().getId() : null,
                appointment.getClinic() != null ? appointment.getClinic().getId() : null,
                appointment.getAppointmentDate(),
                appointment.getStatus(),
                appointment.getDurationMinutes(),
                appointment.getNotes(),
                appointment.getCreatedAt(),
                appointment.getUpdatedAt()
        );
    }
    
    private Appointment convertToEntity(AppointmentDTO appointmentDTO) {
        Appointment appointment = new Appointment();
        appointment.setPatientName(appointmentDTO.getPatientName());
        appointment.setPatientEmail(appointmentDTO.getPatientEmail());
        appointment.setPatientPhone(appointmentDTO.getPatientPhone());
        // Note: For doctor and clinic, we would normally use their IDs but for simplicity we're setting them as null
        appointment.setAppointmentDate(appointmentDTO.getAppointmentDate());
        appointment.setStatus(appointmentDTO.getStatus());
        appointment.setDurationMinutes(appointmentDTO.getDurationMinutes());
        appointment.setNotes(appointmentDTO.getNotes());
        return appointment;
    }
}