package com.example.inventoryservice.models.dto.request;

import java.time.Instant;

public record OrderEvent(
        String orderId,
        String medicineId,
        Integer quantity,
        Instant timestamp
) {
}
