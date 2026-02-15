package com.example.inventory.usecase;

public interface OrderCreatedListener {
    void onOrderCreated(String orderId, String productId, int quantity);
}
