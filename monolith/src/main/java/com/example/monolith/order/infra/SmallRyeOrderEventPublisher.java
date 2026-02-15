package com.example.monolith.order.infra;

import com.example.order.model.Order;
import com.example.order.usecase.OrderEventPublisher;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import org.eclipse.microprofile.reactive.messaging.Channel;
import org.eclipse.microprofile.reactive.messaging.Emitter;

@ApplicationScoped
public class SmallRyeOrderEventPublisher implements OrderEventPublisher {

    @Inject
    @Channel("order-created-out")
    Emitter<String> orderCreatedEmitter;

    @Override
    public void publishOrderCreated(Order order) {
        String event = String.format(
                "{\"orderId\":\"%s\",\"productId\":\"%s\",\"quantity\":%d}",
                order.getId(), order.getProductId(), order.getQuantity());
        orderCreatedEmitter.send(event);
    }
}
