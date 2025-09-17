package fr.oga.notification.kafkaUtils.notifications;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;

import fr.oga.notification.dto.NotificationDto;
import fr.oga.notification.kafkaUtils.BrokerProducerService;
import fr.oga.notification.kafkaUtils.exceptions.MapperException;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Service;

@Service
public class KafkaNotificationServiceImpl implements KafkaNotificationService {

    private static final ObjectMapper mapper = new ObjectMapper();
    private final BrokerProducerService brokerProducerService;
    private final Environment env;

    public KafkaNotificationServiceImpl(BrokerProducerService brokerProducerService, Environment env) {
        this.brokerProducerService = brokerProducerService;
        this.env = env;
    }

    @Override
    public void send(NotificationDto notificationDto) {
        brokerProducerService.sendMessage("notification", toJson(notificationDto));
    }


    /**
     * Convert Object to json
     *
     * @param object object
     * @return string json
     */
    private <T> String toJson(T object) {
        try {
            mapper.registerModule(new JavaTimeModule());
            return mapper.writeValueAsString(object);
        } catch (Exception e) {
            throw new MapperException(e.getMessage());
        }
    }
}
