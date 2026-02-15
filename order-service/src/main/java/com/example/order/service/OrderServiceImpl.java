package com.example.order.service;

import com.example.order.model.Order;
import com.example.order.usecase.CreateOrderUseCase;
import com.example.order.usecase.GetOrderUseCase;
import com.example.order.usecase.OrderEventPublisher;
import com.example.order.usecase.OrderRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@ApplicationScoped
public class OrderServiceImpl implements CreateOrderUseCase, GetOrderUseCase {

    @Inject
    OrderRepository orderRepository;

    @Inject
    OrderEventPublisher orderEventPublisher;

    @Override
    public Order createOrder(String productId, int quantity) {
        Order order = new Order(UUID.randomUUID().toString(), productId, quantity, "CREATED");
        orderRepository.save(order);

        orderEventPublisher.publishOrderCreated(order);

        return order;
    }

    @Override
    public Optional<Order> getOrder(String id) {
        return orderRepository.findById(id);
    }

    @Override
    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }
}
