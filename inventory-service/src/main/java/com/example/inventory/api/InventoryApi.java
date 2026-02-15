package com.example.inventory.api;

import com.example.inventory.model.InventoryItem;
import java.util.List;

public interface InventoryApi {
    List<InventoryItem> getAllStock();
}
