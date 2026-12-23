package com.example.notificationservice.models.services;

import com.example.notificationservice.models.dto.request.OrderEvent;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class NotificationConsumer {

    @KafkaListener(
            topics = "medicine-stock-events",
            groupId = "notification-group"
    )
    public void consume(OrderEvent event) {

        log.info(
                "Hóa đơn cho đơn hàng {} đã được gửi tới khách hàng",
                event.getOrderId()
        );
    }
}
