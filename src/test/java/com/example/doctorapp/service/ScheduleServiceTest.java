package com.example.doctorapp.service;

import com.example.doctorapp.dto.ScheduleDto;
import com.example.doctorapp.model.Schedule;
import com.example.doctorapp.repository.ScheduleRepository;
import com.example.doctorapp.service.impl.ScheduleServiceImpl;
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
public class ScheduleServiceTest {
    
    @Mock
    private ScheduleRepository scheduleRepository;
    
    @InjectMocks
    private ScheduleServiceImpl scheduleService;
    
    @Test
    public void testCreateSchedule() {
        // Given
        ScheduleDto scheduleDto = new ScheduleDto();
        scheduleDto.setDoctorId(1L);
        scheduleDto.setStartTime(LocalDateTime.now());
        scheduleDto.setEndTime(LocalDateTime.now().plusHours(1));
        scheduleDto.setSlotDuration(30);
        scheduleDto.setActive(true);
        
        Schedule schedule = new Schedule();
        schedule.setId(1L);
        schedule.setDoctorId(scheduleDto.getDoctorId());
        schedule.setStartTime(scheduleDto.getStartTime());
        schedule.setEndTime(scheduleDto.getEndTime());
        schedule.setSlotDuration(scheduleDto.getSlotDuration());
        schedule.setActive(scheduleDto.getActive());
        
        when(scheduleRepository.save(any(Schedule.class))).thenReturn(schedule);
        
        // When
        ScheduleDto result = scheduleService.createSchedule(scheduleDto);
        
        // Then
        assertNotNull(result);
        assertEquals(1L, result.getId());
        assertEquals(1L, result.getDoctorId());
        verify(scheduleRepository, times(1)).save(any(Schedule.class));
    }
    
    @Test
    public void testGetSchedule() {
        // Given
        Schedule schedule = new Schedule();
        schedule.setId(1L);
        schedule.setDoctorId(1L);
        schedule.setStartTime(LocalDateTime.now());
        schedule.setEndTime(LocalDateTime.now().plusHours(1));
        schedule.setSlotDuration(30);
        schedule.setActive(true);
        
        when(scheduleRepository.findByIdAndIsActiveTrue(1L)).thenReturn(Optional.of(schedule));
        
        // When
        ScheduleDto result = scheduleService.getSchedule(1L);
        
        // Then
        assertNotNull(result);
        assertEquals(1L, result.getId());
        verify(scheduleRepository, times(1)).findByIdAndIsActiveTrue(1L);
    }
    
    @Test
    public void testGetDoctorSchedules() {
        // Given
        Schedule schedule1 = new Schedule();
        schedule1.setId(1L);
        schedule1.setDoctorId(1L);
        schedule1.setStartTime(LocalDateTime.now());
        schedule1.setEndTime(LocalDateTime.now().plusHours(1));
        schedule1.setSlotDuration(30);
        schedule1.setActive(true);
        
        Schedule schedule2 = new Schedule();
        schedule2.setId(2L);
        schedule2.setDoctorId(1L);
        schedule2.setStartTime(LocalDateTime.now().plusHours(2));
        schedule2.setEndTime(LocalDateTime.now().plusHours(3));
        schedule2.setSlotDuration(30);
        schedule2.setActive(true);
        
        when(scheduleRepository.findByDoctorIdAndIsActiveTrue(1L))
                .thenReturn(Arrays.asList(schedule1, schedule2));
        
        // When
        List<ScheduleDto> result = scheduleService.getDoctorSchedules(1L);
        
        // Then
        assertNotNull(result);
        assertEquals(2, result.size());
        verify(scheduleRepository, times(1)).findByDoctorIdAndIsActiveTrue(1L);
    }
}