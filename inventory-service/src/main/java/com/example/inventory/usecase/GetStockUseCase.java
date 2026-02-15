package com.example.inventory.usecase;

import com.example.inventory.model.InventoryItem;
import java.util.List;

public interface GetStockUseCase {
    List<InventoryItem> getAllStock();
}
