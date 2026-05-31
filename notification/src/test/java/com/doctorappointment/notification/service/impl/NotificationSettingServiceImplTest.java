package com.doctorappointment.notification.service.impl;

import com.doctorappointment.notification.dto.NotificationSettingDto;
import com.doctorappointment.notification.entity.NotificationSetting;
import com.doctorappointment.notification.repository.NotificationSettingRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class NotificationSettingServiceImplTest {
    
    @Mock
    private NotificationSettingRepository notificationSettingRepository;
    
    @InjectMocks
    private NotificationSettingServiceImpl notificationSettingService;
    
    private NotificationSetting testSetting;
    private NotificationSettingDto testDto;
    private String testEmail = "test@example.com";
    
    @BeforeEach
    void setUp() {
        testSetting = new NotificationSetting(testEmail);
        testDto = new NotificationSettingDto(testEmail, true, true, true, true);
    }
    
    @Test
    void testGetSettingsByUser() {
        // Mock repository
        when(notificationSettingRepository.findByUserEmail(testEmail)).thenReturn(testSetting);
        
        // Execute
        NotificationSetting result = notificationSettingService.getSettingsByUser(testEmail);
        
        // Verify
        assertEquals(testSetting, result);
        verify(notificationSettingRepository, times(1)).findByUserEmail(testEmail);
    }
    
    @Test
    void testUpdateSettings() {
        // Mock repository
        when(notificationSettingRepository.findByUserEmail(testEmail)).thenReturn(testSetting);
        when(notificationSettingRepository.save(testSetting)).thenReturn(testSetting);
        
        // Execute
        NotificationSetting result = notificationSettingService.updateSettings(testEmail, testDto);
        
        // Verify
        assertEquals(testSetting, result);
        verify(notificationSettingRepository, times(1)).findByUserEmail(testEmail);
        verify(notificationSettingRepository, times(1)).save(testSetting);
    }
    
    @Test
    void testUpdateSettingsCreatesNew() {
        // Mock repository
        when(notificationSettingRepository.findByUserEmail(testEmail)).thenReturn(null);
        when(notificationSettingRepository.save(any(NotificationSetting.class))).thenReturn(testSetting);
        
        // Execute
        NotificationSetting result = notificationSettingService.updateSettings(testEmail, testDto);
        
        // Verify
        assertNotNull(result);
        verify(notificationSettingRepository, times(1)).findByUserEmail(testEmail);
        verify(notificationSettingRepository, times(1)).save(any(NotificationSetting.class));
    }
    
    @Test
    void testCreateSettingsIfNotExists_Existing() {
        // Mock repository
        when(notificationSettingRepository.findByUserEmail(testEmail)).thenReturn(testSetting);
        
        // Execute
        NotificationSetting result = notificationSettingService.createSettingsIfNotExists(testEmail);
        
        // Verify
        assertEquals(testSetting, result);
        verify(notificationSettingRepository, times(1)).findByUserEmail(testEmail);
        verify(notificationSettingRepository, never()).save(any(NotificationSetting.class));
    }
    
    @Test
    void testCreateSettingsIfNotExists_New() {
        // Mock repository
        when(notificationSettingRepository.findByUserEmail(testEmail)).thenReturn(null);
        when(notificationSettingRepository.save(any(NotificationSetting.class))).thenReturn(testSetting);
        
        // Execute
        NotificationSetting result = notificationSettingService.createSettingsIfNotExists(testEmail);
        
        // Verify
        assertEquals(testSetting, result);
        verify(notificationSettingRepository, times(1)).findByUserEmail(testEmail);
        verify(notificationSettingRepository, times(1)).save(any(NotificationSetting.class));
    }
}