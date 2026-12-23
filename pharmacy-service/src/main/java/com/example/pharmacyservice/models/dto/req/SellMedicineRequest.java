package com.example.pharmacyservice.models.dto.req;

public record SellMedicineRequest(
        String medicineId,
        Integer quantity
) {
}
