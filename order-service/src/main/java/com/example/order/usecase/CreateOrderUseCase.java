package com.example.order.usecase;

import com.example.order.model.Order;

public interface CreateOrderUseCase {
    Order createOrder(String productId, int quantity);
}
