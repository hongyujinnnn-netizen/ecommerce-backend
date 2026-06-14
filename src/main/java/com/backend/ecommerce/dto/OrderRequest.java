package com.backend.ecommerce.dto;

import java.util.List;

public class OrderRequest {
    private String orderNumber;
    private BillingInfo billingInfo;
    private ShippingInfo shippingInfo;
    private String paymentMethod;
    private Double totalPrice;
    private List<OrderProductRequest> products;

    public OrderRequest() {}

    public String getOrderNumber() { return orderNumber; }
    public void setOrderNumber(String orderNumber) { this.orderNumber = orderNumber; }
    public BillingInfo getBillingInfo() { return billingInfo; }
    public void setBillingInfo(BillingInfo billingInfo) { this.billingInfo = billingInfo; }
    public ShippingInfo getShippingInfo() { return shippingInfo; }
    public void setShippingInfo(ShippingInfo shippingInfo) { this.shippingInfo = shippingInfo; }
    public String getPaymentMethod() { return paymentMethod; }
    public void setPaymentMethod(String paymentMethod) { this.paymentMethod = paymentMethod; }
    public Double getTotalPrice() { return totalPrice; }
    public void setTotalPrice(Double totalPrice) { this.totalPrice = totalPrice; }
    public List<OrderProductRequest> getProducts() { return products; }
    public void setProducts(List<OrderProductRequest> products) { this.products = products; }

    public static class BillingInfo {
        private String name;
        private String email;
        private String phone;

        public BillingInfo() {}
        public String getName() { return name; }
        public void setName(String name) { this.name = name; }
        public String getEmail() { return email; }
        public void setEmail(String email) { this.email = email; }
        public String getPhone() { return phone; }
        public void setPhone(String phone) { this.phone = phone; }
    }

    public static class ShippingInfo {
        private String address;
        private String city;
        private String zip;

        public ShippingInfo() {}
        public String getAddress() { return address; }
        public void setAddress(String address) { this.address = address; }
        public String getCity() { return city; }
        public void setCity(String city) { this.city = city; }
        public String getZip() { return zip; }
        public void setZip(String zip) { this.zip = zip; }
    }
}
