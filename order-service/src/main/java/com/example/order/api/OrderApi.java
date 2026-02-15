package com.example.order.api;

import com.example.order.model.Order;
import java.util.List;

public interface OrderApi {
    Order createOrder(CreateOrderRequest request);

    List<Order> getAllOrders();

    Order getOrder(String id);

    class CreateOrderRequest {
        public String productId;
        public int quantity;
    }
}
