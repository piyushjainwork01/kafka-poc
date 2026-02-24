package com.piyush.kafkapoc.consumer;

import com.piyush.kafkapoc.config.KafkaTopicConfig;
import com.piyush.kafkapoc.model.OrderEvent;


import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class OrderConsumer {



    @KafkaListener(topics = KafkaTopicConfig.ORDER_TOPIC,
            groupId = "${spring.kafka.consumer.group-id}")
    public void consumeOrderEvent(OrderEvent orderEvent) {
        log.info("Order received: {}", orderEvent);

    }


}
