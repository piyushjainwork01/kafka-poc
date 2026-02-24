package com.piyush.kafkapoc.config;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;

@Configuration
public class KafkaTopicConfig {

    public static final String ORDER_TOPIC = "order.placed";
    public static final String PAYMENT_TOPIC = "payment.processing";
    public static final String NOTIFICATION_TOPIC = "order.notification";
    public static final String ORDER_DLT_TOPIC = "order.placed.DLT";


    @Bean
    public NewTopic orderTopic() {
        return TopicBuilder.name(ORDER_TOPIC)
                .partitions(3)
                .replicas(1)
                .build();
    }

    @Bean
    public NewTopic paymentTopic() {
        return TopicBuilder.name(PAYMENT_TOPIC)
                .partitions(3)
                .replicas(1)
                .build();
    }

    @Bean
    public NewTopic notificationTopic() {
        return TopicBuilder.name(NOTIFICATION_TOPIC)
                .partitions(3)
                .replicas(1)
                .build();
    }


    @Bean
    public NewTopic orderDltTopic() {
        return TopicBuilder.name(ORDER_DLT_TOPIC)
                .partitions(3)
                .replicas(1)
                .build();
    }

}