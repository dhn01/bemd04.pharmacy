package com.example.pharmacyservice.models.services;

import com.example.pharmacyservice.models.dto.req.OrderEvent;
import org.springframework.kafka.support.SendResult;

import java.util.concurrent.CompletableFuture;

public interface OrderEventProducer {
    CompletableFuture<SendResult<String, OrderEvent>> sendOrderEvent(OrderEvent orderEvent);
}
