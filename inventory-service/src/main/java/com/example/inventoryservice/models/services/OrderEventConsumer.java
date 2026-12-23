package com.example.inventoryservice.models.services;

import com.example.inventoryservice.models.dto.request.OrderEvent;

public interface OrderEventConsumer {
    void consume(OrderEvent event);
}
