package com.example.notificationservice.models.dto.request;

import lombok.Data;

@Data
public class OrderEvent {
    private Long orderId;
    private Long customerId;
    private String customerEmail;
    private Double totalAmount;
}
