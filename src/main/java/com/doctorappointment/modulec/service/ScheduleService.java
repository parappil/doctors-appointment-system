package com.doctorappointment.modulec.service;

import com.doctorappointment.modulec.dto.ScheduleDTO;
import java.util.List;
import java.util.Optional;

public interface ScheduleService {
    List<ScheduleDTO> getAllSchedules();
    Optional<ScheduleDTO> getScheduleById(Long id);
    ScheduleDTO createSchedule(ScheduleDTO scheduleDTO);
    ScheduleDTO updateSchedule(Long id, ScheduleDTO scheduleDTO);
    void deleteSchedule(Long id);
    List<ScheduleDTO> getSchedulesByDoctorId(Long doctorId);
    List<ScheduleDTO> getSchedulesByClinicId(Long clinicId);
}