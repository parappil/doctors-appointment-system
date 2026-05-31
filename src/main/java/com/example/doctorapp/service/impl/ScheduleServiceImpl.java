package com.example.doctorapp.service.impl;

import com.example.doctorapp.dto.ScheduleDto;
import com.example.doctorapp.model.Schedule;
import com.example.doctorapp.repository.ScheduleRepository;
import com.example.doctorapp.service.ScheduleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class ScheduleServiceImpl implements ScheduleService {
    
    @Autowired
    private ScheduleRepository scheduleRepository;
    
    @Override
    public ScheduleDto createSchedule(ScheduleDto scheduleDto) {
        Schedule schedule = new Schedule();
        schedule.setDoctorId(scheduleDto.getDoctorId());
        schedule.setStartTime(scheduleDto.getStartTime());
        schedule.setEndTime(scheduleDto.getEndTime());
        schedule.setSlotDuration(scheduleDto.getSlotDuration());
        schedule.setActive(scheduleDto.getActive());
        
        Schedule savedSchedule = scheduleRepository.save(schedule);
        
        return new ScheduleDto(
                savedSchedule.getId(),
                savedSchedule.getDoctorId(),
                savedSchedule.getStartTime(),
                savedSchedule.getEndTime(),
                savedSchedule.getSlotDuration(),
                savedSchedule.getActive()
        );
    }
    
    @Override
    public ScheduleDto getSchedule(Long id) {
        Optional<Schedule> scheduleOptional = scheduleRepository.findByIdAndIsActiveTrue(id);
        if (scheduleOptional.isPresent()) {
            Schedule schedule = scheduleOptional.get();
            return new ScheduleDto(
                    schedule.getId(),
                    schedule.getDoctorId(),
                    schedule.getStartTime(),
                    schedule.getEndTime(),
                    schedule.getSlotDuration(),
                    schedule.getActive()
            );
        }
        return null;
    }
    
    @Override
    public List<ScheduleDto> getDoctorSchedules(Long doctorId) {
        return scheduleRepository.findByDoctorIdAndIsActiveTrue(doctorId).stream()
                .map(schedule -> new ScheduleDto(
                        schedule.getId(),
                        schedule.getDoctorId(),
                        schedule.getStartTime(),
                        schedule.getEndTime(),
                        schedule.getSlotDuration(),
                        schedule.getActive()
                )).collect(Collectors.toList());
    }
    
    @Override
    public ScheduleDto updateSchedule(Long id, ScheduleDto scheduleDto) {
        Optional<Schedule> scheduleOptional = scheduleRepository.findByIdAndIsActiveTrue(id);
        if (scheduleOptional.isPresent()) {
            Schedule schedule = scheduleOptional.get();
            schedule.setDoctorId(scheduleDto.getDoctorId());
            schedule.setStartTime(scheduleDto.getStartTime());
            schedule.setEndTime(scheduleDto.getEndTime());
            schedule.setSlotDuration(scheduleDto.getSlotDuration());
            schedule.setActive(scheduleDto.getActive());
            
            Schedule updatedSchedule = scheduleRepository.save(schedule);
            
            return new ScheduleDto(
                    updatedSchedule.getId(),
                    updatedSchedule.getDoctorId(),
                    updatedSchedule.getStartTime(),
                    updatedSchedule.getEndTime(),
                    updatedSchedule.getSlotDuration(),
                    updatedSchedule.getActive()
            );
        }
        return null;
    }
    
    @Override
    public void deleteSchedule(Long id) {
        Optional<Schedule> scheduleOptional = scheduleRepository.findByIdAndIsActiveTrue(id);
        if (scheduleOptional.isPresent()) {
            Schedule schedule = scheduleOptional.get();
            schedule.setActive(false);
            scheduleRepository.save(schedule);
        }
    }
    
    @Override
    public List<ScheduleDto> generateAvailableSlots(Long doctorId, LocalDateTime startDate, LocalDateTime endDate) {
        // This is a stub implementation - actual logic should generate slots based on schedule
        List<ScheduleDto> schedules = getDoctorSchedules(doctorId);
        List<ScheduleDto> availableSlots = new ArrayList<>();
        
        // For now, we'll just return the schedules, a more complete implementation would
        // generate actual time slots based on the schedule duration
        return schedules;
    }
}