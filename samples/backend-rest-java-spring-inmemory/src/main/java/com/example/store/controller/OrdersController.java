package com.example.store.controller;

import com.example.store.data.OrderStore;
import com.example.store.model.Order;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
public class OrdersController {

    private final OrderStore store;

    public OrdersController(OrderStore store) {
        this.store = store;
    }

    @GetMapping("/orders")
    public List<Order> getOrders(
            @RequestParam(required = false) Integer productid,
            @RequestParam(required = false) String status) {
        return store.findAll(productid, status);
    }

    @PostMapping("/orders")
    public ResponseEntity<Map<String, Integer>> createOrder(
            @RequestHeader(value = "Authenticate", required = false) String auth,
            @RequestBody Order order) {
        int id = store.create(order);
        return ResponseEntity.ok(Map.of("id", id));
    }

    @GetMapping("/orders/{id}")
    public ResponseEntity<?> getOrder(@PathVariable Integer id) {
        return store.findById(id)
                .<ResponseEntity<?>>map(ResponseEntity::ok)
                .orElse(ResponseEntity.status(404).body(Map.of(
                        "timestamp", "2023-03-17T12:06:56.177+00:00",
                        "status", 404,
                        "error", "Not Found",
                        "message", "Product with id 344 was not found"
                )));
    }

    @PostMapping("/orders/{id}")
    public ResponseEntity<?> updateOrder(
            @PathVariable Integer id,
            @RequestHeader(value = "Authenticate", required = false) String auth,
            @RequestBody Order order) {
        store.update(id, order);
        return ResponseEntity.ok("success");
    }

    @DeleteMapping("/orders/{id}")
    public ResponseEntity<?> deleteOrder(
            @PathVariable Integer id,
            @RequestHeader(value = "Authenticate", required = false) String auth) {
        store.delete(id);
        return ResponseEntity.ok("success");
    }
}
