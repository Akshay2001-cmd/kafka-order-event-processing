
package com.example.kafkademo.model;

import java.math.BigDecimal;

public class OrderEvent {

    private String orderId;
    private String customerId;
    private String productId;
    private int quantity;
    private BigDecimal amount;
    private String status;
    private long timestamp;

    public OrderEvent() {
    }

    public OrderEvent(String orderId, String customerId,
                      String productId, int quantity,
                      BigDecimal amount, String status,
                      long timestamp) {
        this.orderId = orderId;
        this.customerId = customerId;
        this.productId = productId;
        this.quantity = quantity;
        this.amount = amount;
        this.status = status;
        this.timestamp = timestamp;
    }

    public String getOrderId() {
        return orderId;
    }

    public String getCustomerId() {
        return customerId;
    }

    public String getProductId() {
        return productId;
    }

    public int getQuantity() {
        return quantity;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public String getStatus() {
        return status;
    }

    public long getTimestamp() {
        return timestamp;
    }
}
