package com.example.pharmacyservice.models.services.impl;

import com.example.pharmacyservice.models.dto.req.OrderEvent;
import com.example.pharmacyservice.models.services.OrderEventProducer;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.SendResult;
import org.springframework.stereotype.Service;

import java.util.concurrent.CompletableFuture;

@Service
@RequiredArgsConstructor
@Slf4j
public class OrderEventProducerImpl implements OrderEventProducer {
    private static final String TOPIC =
            "medicine-stock-events";

    private final KafkaTemplate<String, OrderEvent> kafkaTemplate;

    @Override
    public CompletableFuture<SendResult<String, OrderEvent>> sendOrderEvent(
            OrderEvent event
    ) {

        String key = event.medicineId();

        return kafkaTemplate.send(
                TOPIC,
                key,
                event
        ).whenComplete((result, exception) -> {

            if (exception == null) {
                log.info(
                        "Sent event successfully: orderId={}, key={}, partition={}",
                        event.orderId(),
                        key,
                        result.getRecordMetadata().partition()
                );
            } else {
                log.error(
                        "Failed to send event: orderId={}",
                        event.orderId(),
                        exception
                );
            }
        });
    }
}
