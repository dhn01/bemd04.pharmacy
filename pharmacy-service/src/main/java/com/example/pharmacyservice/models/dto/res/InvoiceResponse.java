package com.example.pharmacyservice.models.dto.res;

public record InvoiceResponse(
        String invoiceNo,
        String status,
        String message
) {
}
