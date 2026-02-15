package com.example.inventory.service;

import com.example.inventory.model.InventoryItem;
import com.example.inventory.usecase.GetStockUseCase;
import com.example.inventory.usecase.InventoryEventPublisher;
import com.example.inventory.usecase.InventoryRepository;
import com.example.inventory.usecase.OrderCreatedListener;
import com.example.inventory.usecase.ReserveStockUseCase;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

import java.util.List;
import java.util.logging.Logger;

@ApplicationScoped
public class InventoryServiceImpl implements ReserveStockUseCase, GetStockUseCase, OrderCreatedListener {

    private static final Logger LOG = Logger.getLogger(InventoryServiceImpl.class.getName());

    @Inject
    InventoryRepository inventoryRepository;

    @Inject
    InventoryEventPublisher inventoryEventPublisher;

    @Override
    public void onOrderCreated(String orderId, String productId, int quantity) {
        LOG.info("Processing order-created for order " + orderId);
        reserveStock(productId, quantity, orderId);
    }

    @Override
    public void reserveStock(String productId, int quantity, String orderId) {
        inventoryRepository.findByProductId(productId).ifPresentOrElse(item -> {
            if (item.getAvailable() >= quantity) {
                item.setReserved(item.getReserved() + quantity);
                inventoryRepository.save(item);
                LOG.info("Reserved " + quantity + " of " + productId + " for order " + orderId);

                inventoryEventPublisher.publishInventoryReserved(orderId, productId, quantity);
            } else {
                LOG.warning("Insufficient stock for " + productId
                        + ": available=" + item.getAvailable() + ", requested=" + quantity);
            }
        }, () -> LOG.warning("Product not found in inventory: " + productId));
    }

    @Override
    public List<InventoryItem> getAllStock() {
        return inventoryRepository.findAll();
    }
}
