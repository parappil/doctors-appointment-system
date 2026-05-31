package com.doctorappointment.admin.service;

import com.doctorappointment.admin.dto.AppointmentDTO;
import com.doctorappointment.admin.model.Appointment;
import com.doctorappointment.admin.model.Doctor;
import com.doctorappointment.admin.model.Clinic;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface AppointmentService {
    List<AppointmentDTO> getAllAppointments();
    Optional<AppointmentDTO> getAppointmentById(Long id);
    AppointmentDTO createAppointment(AppointmentDTO appointmentDTO);
    AppointmentDTO updateAppointment(Long id, AppointmentDTO appointmentDTO);
    void deleteAppointment(Long id);
    List<AppointmentDTO> getAppointmentsByDoctor(Doctor doctor);
    List<AppointmentDTO> getAppointmentsByClinic(Clinic clinic);
    List<AppointmentDTO> getAppointmentsByDateRange(LocalDateTime startDate, LocalDateTime endDate);
    List<AppointmentDTO> getCompletedAppointmentsByDateRange(LocalDateTime startDate, LocalDateTime endDate);
    List<AppointmentDTO> getAppointmentsByDoctorAndDateRange(Doctor doctor, LocalDateTime startDate, LocalDateTime endDate);
}