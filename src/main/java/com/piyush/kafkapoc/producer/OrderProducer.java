package com.piyush.kafkapoc.producer;

import com.piyush.kafkapoc.config.KafkaTopicConfig;
import com.piyush.kafkapoc.model.OrderEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.SendResult;
import org.springframework.stereotype.Service;

import java.util.concurrent.CompletableFuture;

@Slf4j
@Service
@RequiredArgsConstructor
public class OrderProducer {

    private final KafkaTemplate<String, OrderEvent> kafkaTemplate;

    public void sendOrderEvent(OrderEvent orderEvent) {
        sendEvent(KafkaTopicConfig.ORDER_TOPIC, orderEvent);
    }

    public void sendPaymentEvent(OrderEvent orderEvent) {
        sendEvent(KafkaTopicConfig.PAYMENT_TOPIC, orderEvent);
    }

    // Common private method - code duplication avoid kiya!
    private void sendEvent(String topic, OrderEvent orderEvent) {
        CompletableFuture<SendResult<String, OrderEvent>> future =
                kafkaTemplate.send(topic,
                        orderEvent.getOrderId(),
                        orderEvent);

        future.whenComplete((result, ex) -> {
            if (ex == null) {
                log.info("Event sent successfully | topic={} | orderId={} | partition={} | offset={}",
                        topic,
                        orderEvent.getOrderId(),
                        result.getRecordMetadata().partition(),
                        result.getRecordMetadata().offset());
            } else {
                log.error("Failed to send event | topic={} | orderId={} | error={}",
                        topic,
                        orderEvent.getOrderId(), ex.getMessage());
            }
        });
    }
}