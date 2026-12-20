package com.example.pharmacyservice.models.services.impl;

import com.example.pharmacyservice.models.dto.req.BillRequest;
import com.example.pharmacyservice.models.dto.req.InvoiceRequest;
import com.example.pharmacyservice.models.dto.res.BillResponse;
import com.example.pharmacyservice.models.dto.res.InvoiceResponse;
import com.example.pharmacyservice.models.services.InvoiceService;
import io.github.resilience4j.ratelimiter.RequestNotPermitted;
import io.github.resilience4j.ratelimiter.annotation.RateLimiter;
import io.github.resilience4j.retry.annotation.Retry;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class InvoiceServiceImpl implements InvoiceService {

    @Retry(name = "invoiceRetry", fallbackMethod = "invoiceFallback")
    @RateLimiter(name = "invoiceRL")
    @Override
    public InvoiceResponse createInvoice(String invoiceNo, InvoiceRequest request) {
        log.info("Sending e-invoice {}", invoiceNo);
        return new InvoiceResponse(invoiceNo, "SENT", "E-invoice issued");
    }

    private InvoiceResponse invoiceFallback(String invoiceNo, InvoiceRequest request,
                                            RequestNotPermitted ex) {
        log.warn("Rate limit exceeded for invoice {}", invoiceNo);
        return new InvoiceResponse(invoiceNo, "RATE_LIMITED",
                "Too many invoices, please retry in a few seconds");
    }

    private InvoiceResponse invoiceFallback(String invoiceNo, InvoiceRequest request,
                                            Throwable ex) {
        log.error("E-invoice {} failed after retries: {}", invoiceNo, ex.toString());
        return new InvoiceResponse(invoiceNo, "PENDING",
                "E-invoice service unavailable, invoice queued for later");
    }
}
