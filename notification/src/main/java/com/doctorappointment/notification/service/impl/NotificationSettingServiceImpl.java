package com.doctorappointment.notification.service.impl;

import com.doctorappointment.notification.dto.NotificationSettingDto;
import com.doctorappointment.notification.entity.NotificationSetting;
import com.doctorappointment.notification.repository.NotificationSettingRepository;
import com.doctorappointment.notification.service.NotificationSettingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class NotificationSettingServiceImpl implements NotificationSettingService {
    
    @Autowired
    private NotificationSettingRepository notificationSettingRepository;
    
    @Override
    public NotificationSetting getSettingsByUser(String userEmail) {
        return notificationSettingRepository.findByUserEmail(userEmail);
    }
    
    @Override
    public NotificationSetting updateSettings(String userEmail, NotificationSettingDto settingsDto) {
        NotificationSetting setting = notificationSettingRepository.findByUserEmail(userEmail);
        
        if (setting == null) {
            // Create new settings if they don't exist
            setting = new NotificationSetting(userEmail);
        }
        
        setting.setAppointmentConfirmationEnabled(settingsDto.getAppointmentConfirmationEnabled());
        setting.setAppointmentReminderEnabled(settingsDto.getAppointmentReminderEnabled());
        setting.setQueueStatusChangeEnabled(settingsDto.getQueueStatusChangeEnabled());
        setting.setAiReportDeliveryEnabled(settingsDto.getAiReportDeliveryEnabled());
        
        return notificationSettingRepository.save(setting);
    }
    
    @Override
    public NotificationSetting createSettingsIfNotExists(String userEmail) {
        NotificationSetting setting = notificationSettingRepository.findByUserEmail(userEmail);
        if (setting == null) {
            setting = new NotificationSetting(userEmail);
            setting = notificationSettingRepository.save(setting);
        }
        return setting;
    }
}