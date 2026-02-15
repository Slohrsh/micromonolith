package com.example.monolith.notification.infra;

import com.example.notification.usecase.InventoryReservedListener;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import org.eclipse.microprofile.reactive.messaging.Incoming;

import java.util.logging.Level;
import java.util.logging.Logger;

@ApplicationScoped
public class SmallRyeInventoryReservedListener {

    private static final Logger LOG = Logger.getLogger(SmallRyeInventoryReservedListener.class.getName());

    @Inject
    InventoryReservedListener inventoryReservedListener;

    @Inject
    ObjectMapper objectMapper;

    @Incoming("inventory-reserved-in")
    public void onInventoryReserved(String eventJson) {
        try {
            JsonNode event = objectMapper.readTree(eventJson);
            String orderId = event.get("orderId").asText();
            String productId = event.get("productId").asText();
            int reservedQuantity = event.get("reservedQuantity").asInt();

            LOG.info("Received inventory-reserved event for order " + orderId + " via SmallRye");
            inventoryReservedListener.onInventoryReserved(orderId, productId, reservedQuantity);
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "Failed to process inventory-reserved event", e);
        }
    }
}
