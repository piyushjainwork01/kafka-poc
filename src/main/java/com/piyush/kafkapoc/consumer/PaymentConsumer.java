package com.piyush.kafkapoc.consumer;

import com.piyush.kafkapoc.config.KafkaTopicConfig;
import com.piyush.kafkapoc.model.OrderEvent;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class PaymentConsumer {

    @KafkaListener(topics = KafkaTopicConfig.PAYMENT_TOPIC,
            groupId = "payment-consumer-group")
    public void consumePaymentEvent(OrderEvent orderEvent) {
        log.info("Payment processing for orderId: {}", orderEvent.getOrderId());

    }

}
