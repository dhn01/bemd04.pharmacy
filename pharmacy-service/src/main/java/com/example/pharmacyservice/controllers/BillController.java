package com.example.pharmacyservice.controllers;

import com.example.pharmacyservice.models.dto.req.BillRequest;
import com.example.pharmacyservice.models.dto.res.BillResponse;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.math.RoundingMode;

@RestController
@RefreshScope
@RequestMapping("/api/v1/bill")
public class BillController {

    @Value("${pharmacy.vat-rate}")
    private BigDecimal vatRate;

    @PostMapping
    public BillResponse calculate(@Valid @RequestBody BillRequest request) {
        BigDecimal subtotal = request.items().stream()
                .map(item -> item.unitPrice().multiply(BigDecimal.valueOf(item.quantity())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        BigDecimal vatAmount = subtotal
                .multiply(vatRate)
                .divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP);

        BigDecimal total = subtotal.add(vatAmount);

        return new BillResponse(subtotal, vatRate, vatAmount, total);
    }
}
