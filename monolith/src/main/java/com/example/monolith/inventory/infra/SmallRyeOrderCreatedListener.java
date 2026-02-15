package com.example.monolith.inventory.infra;

import com.example.inventory.usecase.OrderCreatedListener;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import org.eclipse.microprofile.reactive.messaging.Incoming;

import java.util.logging.Level;
import java.util.logging.Logger;

@ApplicationScoped
public class SmallRyeOrderCreatedListener {

    private static final Logger LOG = Logger.getLogger(SmallRyeOrderCreatedListener.class.getName());

    @Inject
    OrderCreatedListener orderCreatedListener;

    @Inject
    ObjectMapper objectMapper;

    @Incoming("order-created-in")
    public void onOrderCreated(String eventJson) {
        try {
            JsonNode event = objectMapper.readTree(eventJson);
            String orderId = event.get("orderId").asText();
            String productId = event.get("productId").asText();
            int quantity = event.get("quantity").asInt();

            LOG.info("Received order-created event for order " + orderId + " via SmallRye");
            orderCreatedListener.onOrderCreated(orderId, productId, quantity);
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "Failed to process order-created event", e);
        }
    }
}
