package com.example.presta.order.controller;

import org.springframework.web.bind.annotation.*;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

@RestController
@RequestMapping("/orders")
public class OrderController {
    private final Map<UUID, Order> db = new ConcurrentHashMap<>();

    @PostMapping
    public Order create(@RequestBody CreateOrderRequest req) {
        Order o = new Order(UUID.randomUUID(), req.getUserId(), OrderState.CREADO);
        db.put(o.getId(), o);
        // Simular flujo
        o.setState(OrderState.RESERVADO);
        o.setState(OrderState.EN_PAGO);
        o.setState(OrderState.PAGADO);
        return o;
    }
}

class CreateOrderRequest {
    private UUID userId;
    public UUID getUserId() { return userId; }
    public void setUserId(UUID userId) { this.userId = userId; }
}

enum OrderState { CREADO, RESERVADO, EN_PAGO, PAGADO, FALLIDO, COMPLETADO, CANCELADO }

class Order {
    private UUID id;
    private UUID userId;
    private OrderState state;
    public Order(UUID id, UUID userId, OrderState state) { this.id = id; this.userId = userId; this.state = state; }
    public UUID getId() { return id; }
    public UUID getUserId() { return userId; }
    public OrderState getState() { return state; }
    public void setState(OrderState state) { this.state = state; }
}