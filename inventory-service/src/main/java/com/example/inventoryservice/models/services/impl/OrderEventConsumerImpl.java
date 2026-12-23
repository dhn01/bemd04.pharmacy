package com.example.inventoryservice.models.services.impl;

import com.example.inventoryservice.models.dto.request.OrderEvent;
import com.example.inventoryservice.models.services.InventoryService;
import com.example.inventoryservice.models.services.OrderEventConsumer;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class OrderEventConsumerImpl implements OrderEventConsumer {
    private final InventoryService inventoryService;

    @KafkaListener(
            topics = "medicine-stock-events",
            groupId = "inventory-group"
    )
    @Override
    public void consume(OrderEvent event) {

        log.info("Received order event: {}", event);

        inventoryService.decreaseStock(
                event.medicineId(),
                event.quantity()
        );

        log.info(
                "Stock updated successfully for medicine: {}",
                event.medicineId()
        );
    }
}
