package fr.oga.notification.kafkaUtils.webSocketConsumer;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;

import fr.oga.notification.dto.NotificationDto;
import fr.oga.notification.kafkaUtils.exceptions.MapperException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Component;


@Slf4j
@Component
public class KafkaConsumer {

    private static final ObjectMapper mapper = new ObjectMapper();
    @Autowired
    SimpMessagingTemplate template;

    @KafkaListener(topics = "notification", groupId = "notif-group", containerFactory = "kafkaListenerContainerFactory")
    public void listenSenderEmail(String data) {

        NotificationDto notificationDto = fromJson(data, NotificationDto.class);

        log.info("Consumed message from ms: {} : testing" , data);
        template.convertAndSend("/topic/notif/"+notificationDto.getReceiverId(), notificationDto);

    }


    /**
     * Convert json to Object
     * @param json String json value
     * @param clazz Instances of the class
     * @param <T> Object Class
     * @return Object class
     */
    private <T> T fromJson(String json, Class<T> clazz) {
        try {
            mapper.registerModule(new JavaTimeModule());
            return mapper.readValue(json, clazz);
        } catch (Exception e) {
            throw new MapperException(e.getMessage());
        }
    }
}
