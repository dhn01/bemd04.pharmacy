package com.example.pharmacyservice.models.dto.req;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;

import java.util.List;

public record BillRequest(
        @NotEmpty List<@Valid BillItemRequest> items
) {
}
