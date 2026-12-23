package com.example.pharmacyservice.models.services.impl;

import com.example.pharmacyservice.clients.WarehouseClient;
import com.example.pharmacyservice.models.dto.req.OrderEvent;
import com.example.pharmacyservice.models.dto.req.SellMedicineRequest;
import com.example.pharmacyservice.models.services.MedicineService;
import com.example.pharmacyservice.models.services.OrderEventProducer;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class MedicineServiceImpl implements MedicineService {
    private final WarehouseClient warehouseClient;
    private final OrderEventProducer eventProducer;

    @Override
    @CircuitBreaker(
            name = "warehouseCB",
            fallbackMethod = "checkWarehouseFallback"
    )
    public String getMedicineFromWareHouse(Long medicineId) {
        return warehouseClient.getMedicineFromWareHouse(medicineId);
    }

    @Override
    public OrderEvent sellMedicine(SellMedicineRequest sellMedicineRequest) {
        String orderId = UUID.randomUUID().toString();

        OrderEvent orderEvent = new OrderEvent(
                orderId,
                sellMedicineRequest.medicineId(),
                sellMedicineRequest.quantity(),
                Instant.now()
        );

        eventProducer.sendOrderEvent(orderEvent);
        return orderEvent;
    }

    private String checkWarehouseFallback(Long medicineId, Throwable ex) {
        log.warn("Warehouse unavailable for {}: {}", medicineId, ex.toString());
        return "Không thể kết nối kho tổng. Hệ thống sẽ sử dụng dữ liệu tồn kho cục bộ để tiếp tục giao dịch";
    }
}
