package com.example.week7kafka.listener;

import com.example.week7kafka.config.KafkaConfig;
import com.example.week7kafka.model.OrderEvent;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

@Component
public class OrderEventsListener {

    // Thread-safe in-memory store
    private static final List<OrderEvent> EVENTS = new CopyOnWriteArrayList<>();

    @KafkaListener(topics = KafkaConfig.TOPIC_NAME, groupId = "order-consumers")
    public void onMessage(ConsumerRecord<String, OrderEvent> record) {

        OrderEvent event = record.value();
        if (event != null) {
            EVENTS.add(event);
        }

        System.out.println("---- Kafka Consumer Received ----");
        System.out.println("OrderId: " + event.getOrderId());
        System.out.println("---------------------------------");
    }

    public static List<OrderEvent> getEvents() {
        return EVENTS;
    }
}
