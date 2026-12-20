package com.example.pharmacyservice.models.dto.res;

import java.math.BigDecimal;

public record BillResponse(
        BigDecimal subtotal,
        BigDecimal vatRate,
        BigDecimal vatAmount,
        BigDecimal total
) {}
