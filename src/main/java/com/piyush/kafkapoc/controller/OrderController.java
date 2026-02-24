package com.piyush.kafkapoc.controller;

import com.piyush.kafkapoc.model.OrderEvent;
import com.piyush.kafkapoc.producer.OrderProducer;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderProducer orderProducer;

    @PostMapping("/place")
    public ResponseEntity<String> placeOrder(@RequestBody OrderEvent orderEvent) {
        String orderId = UUID.randomUUID().toString();
        orderEvent.setOrderId(orderId);
        orderEvent.setStatus("PLACED");

        // Order topic pe bhejo
        orderProducer.sendOrderEvent(orderEvent);

        // Payment topic pe bhi bhejo
        orderEvent.setStatus("PAYMENT_PROCESSING");
        orderProducer.sendPaymentEvent(orderEvent);

        return ResponseEntity.ok("Order placed! OrderId: " + orderId);
    }
}