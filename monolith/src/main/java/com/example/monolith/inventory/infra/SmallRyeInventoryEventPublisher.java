package com.example.monolith.inventory.infra;

import com.example.inventory.usecase.InventoryEventPublisher;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import org.eclipse.microprofile.reactive.messaging.Channel;
import org.eclipse.microprofile.reactive.messaging.Emitter;

@ApplicationScoped
public class SmallRyeInventoryEventPublisher implements InventoryEventPublisher {

    @Inject
    @Channel("inventory-reserved-out")
    Emitter<String> inventoryReservedEmitter;

    @Override
    public void publishInventoryReserved(String orderId, String productId, int reservedQuantity) {
        String event = String.format(
                "{\"orderId\":\"%s\",\"productId\":\"%s\",\"reservedQuantity\":%d}",
                orderId, productId, reservedQuantity);
        inventoryReservedEmitter.send(event);
    }
}
