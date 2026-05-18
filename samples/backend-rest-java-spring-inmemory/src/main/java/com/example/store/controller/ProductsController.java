package com.example.store.controller;

import com.example.store.data.ProductStore;
import com.example.store.model.Product;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.Map;

@RestController
public class ProductsController {

    private final ProductStore store;

    public ProductsController(ProductStore store) {
        this.store = store;
    }

    @GetMapping("/products")
    public List<Product> getProducts(@RequestParam(required = false) String type) {
        return store.findAll(type);
    }

    @PostMapping("/products")
    public ResponseEntity<Map<String, Integer>> createProduct(
            @RequestHeader(value = "Authenticate", required = false) String auth,
            @RequestBody Product product) {
        int id = store.create(product);
        return ResponseEntity.ok(Map.of("id", id));
    }

    @GetMapping("/products/{id}")
    public ResponseEntity<?> getProduct(@PathVariable Integer id) {
        return store.findById(id)
                .<ResponseEntity<?>>map(ResponseEntity::ok)
                .orElse(ResponseEntity.status(404).body(Map.of(
                        "timestamp", "2023-03-17T12:06:56.177+00:00",
                        "status", 404,
                        "error", "Not Found",
                        "message", "Not found"
                )));
    }

    @PostMapping("/products/{id}")
    public ResponseEntity<?> updateProduct(
            @PathVariable Integer id,
            @RequestHeader(value = "Authenticate", required = false) String auth,
            @RequestBody Product product) {
        store.update(id, product);
        return ResponseEntity.ok("success");
    }

    @DeleteMapping("/products/{id}")
    public ResponseEntity<?> deleteProduct(
            @PathVariable Integer id,
            @RequestHeader(value = "Authenticate", required = false) String auth) {
        store.delete(id);
        return ResponseEntity.ok("success");
    }

    @PutMapping(value = "/products/{id}/image", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<?> uploadImage(
            @PathVariable Integer id,
            @RequestPart("image") MultipartFile image) {
        return ResponseEntity.ok(Map.of(
                "message", "Product image updated successfully",
                "productId", id
        ));
    }
}
