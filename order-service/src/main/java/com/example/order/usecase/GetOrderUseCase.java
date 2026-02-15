package com.example.order.usecase;

import com.example.order.model.Order;
import java.util.List;
import java.util.Optional;

public interface GetOrderUseCase {
    Optional<Order> getOrder(String id);
    List<Order> getAllOrders();
}
