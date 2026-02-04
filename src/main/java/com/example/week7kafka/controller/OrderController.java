package com.example.week7kafka.controller;

import com.example.week7kafka.listener.OrderEventsListener;
import com.example.week7kafka.model.OrderEvent;
import com.example.week7kafka.service.OrderProducerService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final OrderProducerService producerService;

    public OrderController(OrderProducerService producerService) {
        this.producerService = producerService;
    }

    @PostMapping("/publish")
    public ResponseEntity<String> publishOrder(@RequestBody OrderEvent orderEvent) {

        if (orderEvent.getStatus() == null || orderEvent.getStatus().isEmpty()) {
            orderEvent.setStatus("CREATED");
        }

        producerService.sendOrderEvent(orderEvent);
        return ResponseEntity.ok("Order event published for orderId=" + orderEvent.getOrderId());
    }

    @GetMapping("/all")
    public ResponseEntity<List<OrderEvent>> getAll() {
        return ResponseEntity.ok(OrderEventsListener.getEvents());
    }
}
