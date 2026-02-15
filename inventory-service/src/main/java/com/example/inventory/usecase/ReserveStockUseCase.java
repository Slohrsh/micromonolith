package com.example.inventory.usecase;

public interface ReserveStockUseCase {
    void reserveStock(String productId, int quantity, String orderId);
}
