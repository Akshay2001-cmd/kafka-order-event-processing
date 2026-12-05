
package com.example.kafkademo.consumer;

import com.example.kafkademo.model.OrderEvent;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class OrderConsumer {

    @KafkaListener(
            topics = "orders",
            groupId = "order-group"
    )
    public void consumeOrder(OrderEvent order) {
        if ("FAIL-DLT-001".equals(order.getOrderId())) {
            throw new RuntimeException("Simulated order processing failure");
        }

        System.out.println("ORDER RECEIVED");
        System.out.println("Order ID: " + order.getOrderId());
        System.out.println("Customer ID: " + order.getCustomerId());
        System.out.println("Product ID: " + order.getProductId());
        System.out.println("Quantity: " + order.getQuantity());
        System.out.println("Amount: " + order.getAmount());
        System.out.println("Status: " + order.getStatus());
        System.out.println("Timestamp: " + order.getTimestamp());
    }
}
