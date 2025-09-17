package fr.oga.notification.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class NotificationDto {

    private Object commandDto;
    private String receiverId;
    private String senderId;
    private NotificationType notificationType;
}
