package com.example.inventory.model;

public class InventoryItem {

    private String productId;
    private int stock;
    private int reserved;

    public InventoryItem() {
    }

    public InventoryItem(String productId, int stock, int reserved) {
        this.productId = productId;
        this.stock = stock;
        this.reserved = reserved;
    }

    public String getProductId() { return productId; }
    public void setProductId(String productId) { this.productId = productId; }

    public int getStock() { return stock; }
    public void setStock(int stock) { this.stock = stock; }

    public int getReserved() { return reserved; }
    public void setReserved(int reserved) { this.reserved = reserved; }

    public int getAvailable() { return stock - reserved; }
}
