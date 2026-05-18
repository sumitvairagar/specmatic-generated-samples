package com.example.store.data;

import com.example.store.model.Product;
import org.springframework.stereotype.Component;

import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

@Component
public class ProductStore {
    private final Map<Integer, Product> products = new LinkedHashMap<>();
    private final AtomicInteger nextId = new AtomicInteger(100);

    public ProductStore() {
        products.put(10, new Product(10, "XYZ Phone", "gadget", 10));
    }

    public List<Product> findAll(String type) {
        if (type == null || type.isEmpty()) {
            return new ArrayList<>(products.values());
        }
        return products.values().stream()
                .filter(p -> type.equals(p.getType()))
                .collect(Collectors.toList());
    }

    public Optional<Product> findById(Integer id) {
        return Optional.ofNullable(products.get(id));
    }

    public int create(Product product) {
        int id = nextId.getAndIncrement();
        product.setId(id);
        products.put(id, product);
        return id;
    }

    public void update(Integer id, Product product) {
        product.setId(id);
        products.put(id, product);
    }

    public void delete(Integer id) {
        products.remove(id);
    }

    public boolean exists(Integer id) {
        return products.containsKey(id);
    }
}
