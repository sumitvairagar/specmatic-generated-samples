package com.example.store.model;

public class Order {
    private Integer id;
    private Integer productid;
    private Integer count;
    private String status;

    public Order() {}

    public Order(Integer id, Integer productid, Integer count, String status) {
        this.id = id;
        this.productid = productid;
        this.count = count;
        this.status = status;
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public Integer getProductid() { return productid; }
    public void setProductid(Integer productid) { this.productid = productid; }
    public Integer getCount() { return count; }
    public void setCount(Integer count) { this.count = count; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
