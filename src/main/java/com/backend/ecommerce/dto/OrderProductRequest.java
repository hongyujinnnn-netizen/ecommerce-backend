package com.backend.ecommerce.dto;

public class OrderProductRequest {
    private Long id;
    private String name;
    private Double price;
    private Integer qty;
    private Double totalPrice;
    private String image;

    public OrderProductRequest() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public Double getPrice() { return price; }
    public void setPrice(Double price) { this.price = price; }
    public Integer getQty() { return qty; }
    public void setQty(Integer qty) { this.qty = qty; }
    public Double getTotalPrice() { return totalPrice; }
    public void setTotalPrice(Double totalPrice) { this.totalPrice = totalPrice; }
    public String getImage() { return image; }
    public void setImage(String image) { this.image = image; }
}
