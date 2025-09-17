package fr.oga.notification.kafkaUtils.notifications;


import fr.oga.notification.dto.NotificationDto;

public interface KafkaNotificationService {

    /**
     * Send notification
     * @param notificationDto model of notification
     */
    void send(NotificationDto notificationDto);
}
