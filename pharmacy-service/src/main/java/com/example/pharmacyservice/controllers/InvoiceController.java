package com.example.pharmacyservice.controllers;

import com.example.pharmacyservice.models.dto.req.InvoiceRequest;
import com.example.pharmacyservice.models.dto.res.InvoiceResponse;
import com.example.pharmacyservice.models.services.InvoiceService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/invoices")
public class InvoiceController {

    private final InvoiceService invoiceService;

    public InvoiceController(InvoiceService invoiceService) {
        this.invoiceService = invoiceService;
    }

    @PostMapping
    public ResponseEntity<?> create(@Valid @RequestBody InvoiceRequest request) {
        String invoiceNo = "INV-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        InvoiceResponse response = invoiceService.createInvoice(invoiceNo, request);

        HttpStatus status = switch (response.status()) {
            case "SENT" -> HttpStatus.CREATED;
            case "RATE_LIMITED" -> HttpStatus.TOO_MANY_REQUESTS;
            default -> HttpStatus.ACCEPTED;
        };
        return ResponseEntity.status(status).body(response);
    }
}
