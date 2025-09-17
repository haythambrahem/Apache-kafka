package fr.oga.notification.kafkaUtils;

import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.SendResult;
import org.springframework.stereotype.Service;

import java.util.concurrent.CompletableFuture;

/**
 * <h2>BrokerProducerService</h2>
 */
@Slf4j
@Service
public class BrokerProducerService {

    private final KafkaTemplate<Integer, String> kafkaTemplate;

    public BrokerProducerService(KafkaTemplate<Integer, String> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void sendMessage(String topic, String message) {
        // the KafkaTemplate provides asynchronous send methods returning a CompletableFuture
        CompletableFuture<SendResult<Integer, String>> future = kafkaTemplate.send(topic, message);

        // you can register a callback with the CompletableFuture to receive the result of the send asynchronously
        future.whenComplete((result, ex) -> {
            if (ex == null) {
                log.info("sent message='{}' with offset={}", message, result.getRecordMetadata().offset());
            } else {
                log.error("unable to send message='{}'", message, ex);
            }
        });
    }
}
