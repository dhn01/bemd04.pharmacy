package com.example.pharmacyservice.models.dto.req;

import java.time.Instant;

public record OrderEvent(
        String orderId,
        String medicineId,
        Integer quantity,
        Instant timestamp
) {
}
