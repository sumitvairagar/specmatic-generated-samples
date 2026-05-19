package com.example.store.model;

public record Product(String id, String name, Integer inventory, ProductType type) {
}
