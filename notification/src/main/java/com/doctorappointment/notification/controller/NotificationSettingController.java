package com.doctorappointment.notification.controller;

import com.doctorappointment.notification.dto.NotificationSettingDto;
import com.doctorappointment.notification.entity.NotificationSetting;
import com.doctorappointment.notification.service.NotificationSettingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/notification-settings")
@CrossOrigin(origins = "*")
public class NotificationSettingController {
    
    @Autowired
    private NotificationSettingService notificationSettingService;
    
    /**
     * Get notification settings for a user
     * @param userEmail email of user
     * @return notification settings
     */
    @GetMapping("/user/{userEmail}")
    public ResponseEntity<NotificationSetting> getSettingsByUser(@PathVariable String userEmail) {
        NotificationSetting settings = notificationSettingService.getSettingsByUser(userEmail);
        if (settings == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(settings);
    }
    
    /**
     * Update notification settings for a user
     * @param userEmail email of user
     * @param settingsDto settings to update
     * @return updated notification settings
     */
    @PutMapping("/user/{userEmail}")
    public ResponseEntity<NotificationSetting> updateSettings(
            @PathVariable String userEmail,
            @RequestBody NotificationSettingDto settingsDto) {
        NotificationSetting settings = notificationSettingService.updateSettings(userEmail, settingsDto);
        return ResponseEntity.ok(settings);
    }
    
    /**
     * Create notification settings for a user
     * @param userEmail email of user
     * @return created notification settings
     */
    @PostMapping("/user/{userEmail}")
    public ResponseEntity<NotificationSetting> createSettings(@PathVariable String userEmail) {
        NotificationSetting settings = notificationSettingService.createSettingsIfNotExists(userEmail);
        return ResponseEntity.ok(settings);
    }
}