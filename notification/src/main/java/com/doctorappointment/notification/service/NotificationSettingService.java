package com.doctorappointment.notification.service;

import com.doctorappointment.notification.dto.NotificationSettingDto;
import com.doctorappointment.notification.entity.NotificationSetting;

public interface NotificationSettingService {
    
    /**
     * Get notification settings for a user
     * @param userEmail email of user
     * @return notification settings
     */
    NotificationSetting getSettingsByUser(String userEmail);
    
    /**
     * Update notification settings for a user
     * @param userEmail email of user
     * @param settingsDto settings to update
     * @return updated notification settings
     */
    NotificationSetting updateSettings(String userEmail, NotificationSettingDto settingsDto);
    
    /**
     * Create notification settings for a user if they don't exist
     * @param userEmail email of user
     * @return created notification settings
     */
    NotificationSetting createSettingsIfNotExists(String userEmail);
}