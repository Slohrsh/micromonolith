package com.example.notification.usecase;

public interface InventoryReservedListener {
    void onInventoryReserved(String orderId, String productId, int reservedQuantity);
}
