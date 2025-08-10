package com.EY.OnlineFoodOrdering_System.controller;


import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.EY.OnlineFoodOrdering_System.pojo.FoodOrder;
import com.EY.OnlineFoodOrdering_System.pojo.OrderStatus;
import com.EY.OnlineFoodOrdering_System.service.OrderService;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/orders")
public class OrderController {
    private final OrderService service;
    public OrderController(OrderService service) { this.service = service; }

    // Request body: { "customerId": 1, "items": { "2": 1, "3": 2 } }
    @PostMapping("/place")
    public ResponseEntity<FoodOrder> placeOrder(@RequestBody Map<String, Object> payload) {
        Long customerId = Long.valueOf(payload.get("customerId").toString());
        // items map: menuItemId -> qty
        Map<String, Integer> itemsRaw = (Map<String, Integer>) payload.get("items");
        // convert keys to Long
        Map<Long, Integer> items = new java.util.HashMap<>();
        itemsRaw.forEach((k,v) -> items.put(Long.valueOf(k), v));
        return ResponseEntity.ok(service.placeOrder(customerId, items));
    }

    @GetMapping("/{id}")
    public ResponseEntity<FoodOrder> get(@PathVariable Long id) {
        return ResponseEntity.ok(service.getOrder(id));
    }

    @PutMapping("/{id}/status")
    public ResponseEntity<FoodOrder> updateStatus(@PathVariable Long id, @RequestParam OrderStatus status) {
        return ResponseEntity.ok(service.updateStatus(id, status));
    }

    @PostMapping("/{id}/cancel")
    public ResponseEntity<Void> cancel(@PathVariable Long id) {
        service.cancelOrder(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping
    public ResponseEntity<List<FoodOrder>> all() {
        return ResponseEntity.ok(service.getAllOrders());
    }
}

