package com.example.order.usecase;

import com.example.order.model.Order;

public interface OrderEventPublisher {
    void publishOrderCreated(Order order);
}
