package com.example.inventoryservice.models.services.impl;

import com.example.inventoryservice.models.repositories.MedicineRepository;
import com.example.inventoryservice.models.services.InventoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class InventoryServiceImpl implements InventoryService {

    private final MedicineRepository medicineRepository;

    @Override
    public void decreaseStock(String medicineId, Integer quantity) {
        if (quantity == null || quantity <= 0) {
            throw new IllegalArgumentException(
                    "Quantity must be greater than zero"
            );
        }

        int updatedRows = medicineRepository.decreaseStock(
                medicineId,
                quantity
        );

        if (updatedRows == 0) {
            throw new IllegalStateException(
                    "Medicine not found or insufficient stock: "
                            + medicineId
            );
        }
    }
}
