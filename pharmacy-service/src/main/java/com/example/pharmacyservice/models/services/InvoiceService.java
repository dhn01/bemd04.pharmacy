package com.example.pharmacyservice.models.services;

import com.example.pharmacyservice.models.dto.req.BillRequest;
import com.example.pharmacyservice.models.dto.req.InvoiceRequest;
import com.example.pharmacyservice.models.dto.res.BillResponse;
import com.example.pharmacyservice.models.dto.res.InvoiceResponse;

public interface InvoiceService {
    InvoiceResponse createInvoice(String invoiceNo, InvoiceRequest invoiceRequest);
}
