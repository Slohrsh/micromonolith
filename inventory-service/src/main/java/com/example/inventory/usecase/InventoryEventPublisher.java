package com.example.inventory.usecase;

public interface InventoryEventPublisher {
    void publishInventoryReserved(String orderId, String productId, int reservedQuantity);
}
