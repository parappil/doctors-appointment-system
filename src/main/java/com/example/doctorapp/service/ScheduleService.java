package com.example.doctorapp.service;

import com.example.doctorapp.dto.ScheduleDto;
import com.example.doctorapp.model.Schedule;
import java.time.LocalDateTime;
import java.util.List;

public interface ScheduleService {
    ScheduleDto createSchedule(ScheduleDto scheduleDto);
    ScheduleDto getSchedule(Long id);
    List<ScheduleDto> getDoctorSchedules(Long doctorId);
    ScheduleDto updateSchedule(Long id, ScheduleDto scheduleDto);
    void deleteSchedule(Long id);
    List<ScheduleDto> generateAvailableSlots(Long doctorId, LocalDateTime startDate, LocalDateTime endDate);
}