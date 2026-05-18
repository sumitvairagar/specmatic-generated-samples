package com.example.store.model;

public class Product {
    private Integer id;
    private String name;
    private String type;
    private Integer inventory;

    public Product() {}

    public Product(Integer id, String name, String type, Integer inventory) {
        this.id = id;
        this.name = name;
        this.type = type;
        this.inventory = inventory;
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    public Integer getInventory() { return inventory; }
    public void setInventory(Integer inventory) { this.inventory = inventory; }
}
