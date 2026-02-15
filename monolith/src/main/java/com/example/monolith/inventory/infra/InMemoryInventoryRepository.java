package com.example.monolith.inventory.infra;

import com.example.inventory.model.InventoryItem;
import com.example.inventory.usecase.InventoryRepository;
import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.logging.Logger;

@ApplicationScoped
public class InMemoryInventoryRepository implements InventoryRepository {

    private static final Logger LOG = Logger.getLogger(InMemoryInventoryRepository.class.getName());

    private final Map<String, InventoryItem> store = new ConcurrentHashMap<>();

    @PostConstruct
    void init() {
        // Pre-populate with sample inventory
        store.put("LAPTOP", new InventoryItem("LAPTOP", 100, 0));
        store.put("PHONE", new InventoryItem("PHONE", 200, 0));
        store.put("TABLET", new InventoryItem("TABLET", 50, 0));
        LOG.info("Inventory initialized with sample data: LAPTOP(100), PHONE(200), TABLET(50)");
    }

    @Override
    public void save(InventoryItem item) {
        store.put(item.getProductId(), item);
    }

    @Override
    public Optional<InventoryItem> findByProductId(String productId) {
        return Optional.ofNullable(store.get(productId));
    }

    @Override
    public List<InventoryItem> findAll() {
        return new ArrayList<>(store.values());
    }
}
