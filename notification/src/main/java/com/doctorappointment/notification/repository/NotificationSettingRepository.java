package com.doctorappointment.notification.repository;

import com.doctorappointment.notification.entity.NotificationSetting;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface NotificationSettingRepository extends JpaRepository<NotificationSetting, Long> {
    
    /**
     * Find notification settings by user email
     * @param userEmail email of user
     * @return notification settings
     */
    NotificationSetting findByUserEmail(String userEmail);
}