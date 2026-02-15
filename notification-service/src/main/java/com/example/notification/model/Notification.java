package com.example.notification.model;

import java.time.Instant;

public class Notification {

    private String id;
    private String orderId;
    private String message;
    private Instant createdAt;

    public Notification() {
    }

    public Notification(String id, String orderId, String message, Instant createdAt) {
        this.id = id;
        this.orderId = orderId;
        this.message = message;
        this.createdAt = createdAt;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getOrderId() { return orderId; }
    public void setOrderId(String orderId) { this.orderId = orderId; }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }

    public Instant getCreatedAt() { return createdAt; }
    public void setCreatedAt(Instant createdAt) { this.createdAt = createdAt; }
}
