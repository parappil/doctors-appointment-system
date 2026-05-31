package com.doctorappointment.notification.repository;

import com.doctorappointment.notification.entity.Notification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface NotificationRepository extends JpaRepository<Notification, Long> {
    
    /**
     * Find all notifications by recipient email
     * @param recipientEmail email of recipient
     * @return list of notifications
     */
    List<Notification> findByRecipientEmail(String recipientEmail);
    
    /**
     * Find all notifications by notification type
     * @param notificationType type of notification
     * @return list of notifications
     */
    List<Notification> findByNotificationType(String notificationType);
}