package com.example.inventory.usecase;

import com.example.inventory.model.InventoryItem;
import java.util.List;
import java.util.Optional;

public interface InventoryRepository {
    void save(InventoryItem item);
    Optional<InventoryItem> findByProductId(String productId);
    List<InventoryItem> findAll();
}
