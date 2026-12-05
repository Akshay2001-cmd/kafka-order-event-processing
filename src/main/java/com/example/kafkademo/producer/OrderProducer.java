
package com.example.kafkademo.producer;

import com.example.kafkademo.model.OrderEvent;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class OrderProducer {

    private static final String TOPIC = "orders";

    private final KafkaTemplate<String, OrderEvent> kafkaTemplate;

    public OrderProducer(KafkaTemplate<String, OrderEvent> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void sendOrder(OrderEvent order) {

        kafkaTemplate.send(
                TOPIC,
                order.getOrderId(),
                order
        );

        System.out.println("Order sent to Kafka: " + order.getOrderId());
    }
}
