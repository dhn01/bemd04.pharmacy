package com.example.inventoryservice.models.services;

public interface InventoryService {
    void decreaseStock(String medicineId, Integer quantity);
}
