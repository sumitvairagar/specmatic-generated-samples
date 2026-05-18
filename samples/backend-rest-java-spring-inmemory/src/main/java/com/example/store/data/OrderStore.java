package com.example.store.data;

import com.example.store.model.Order;
import org.springframework.stereotype.Component;

import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

@Component
public class OrderStore {
    private final Map<Integer, Order> orders = new LinkedHashMap<>();
    private final AtomicInteger nextId = new AtomicInteger(100);

    public OrderStore() {
        orders.put(10, new Order(10, 10, 2, "pending"));
    }

    public List<Order> findAll(Integer productid, String status) {
        return orders.values().stream()
                .filter(o -> productid == null || productid.equals(o.getProductid()))
                .filter(o -> status == null || status.isEmpty() || status.equals(o.getStatus()))
                .collect(Collectors.toList());
    }

    public Optional<Order> findById(Integer id) {
        return Optional.ofNullable(orders.get(id));
    }

    public int create(Order order) {
        int id = nextId.getAndIncrement();
        order.setId(id);
        orders.put(id, order);
        return id;
    }

    public void update(Integer id, Order order) {
        order.setId(id);
        orders.put(id, order);
    }

    public void delete(Integer id) {
        orders.remove(id);
    }

    public boolean exists(Integer id) {
        return orders.containsKey(id);
    }
}
