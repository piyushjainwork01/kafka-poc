package com.piyush.kafkapoc.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OrderEvent {
    private String orderId;
    private String customerId;
    private String productName;
    private Integer quantity;
    private Double totalAmount;
    private String status; // PLACED, PAYMENT_PROCESSING, CONFIRMED, FAILED
}
