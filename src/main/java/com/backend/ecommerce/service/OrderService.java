package com.backend.ecommerce.service;

import com.backend.ecommerce.dto.OrderProductRequest;
import com.backend.ecommerce.dto.OrderRequest;
import com.backend.ecommerce.entity.Order;
import com.backend.ecommerce.entity.OrderItem;
import com.backend.ecommerce.entity.Product;
import com.backend.ecommerce.repository.OrderRepository;
import com.backend.ecommerce.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class OrderService {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private ProductRepository productRepository;

    @Transactional
    public Order placeOrder(OrderRequest orderRequest) {
        Order order = new Order();
        order.setOrderNumber(orderRequest.getOrderNumber());
        
        if (orderRequest.getBillingInfo() != null) {
            order.setBillingName(orderRequest.getBillingInfo().getName());
            order.setBillingEmail(orderRequest.getBillingInfo().getEmail());
            order.setBillingPhone(orderRequest.getBillingInfo().getPhone());
        }

        if (orderRequest.getShippingInfo() != null) {
            order.setShippingAddress(orderRequest.getShippingInfo().getAddress());
            order.setShippingCity(orderRequest.getShippingInfo().getCity());
            order.setShippingZip(orderRequest.getShippingInfo().getZip());
        }

        order.setPaymentMethod(orderRequest.getPaymentMethod());
        order.setTotalPrice(orderRequest.getTotalPrice());

        if (orderRequest.getProducts() != null) {
            for (OrderProductRequest productReq : orderRequest.getProducts()) {
                OrderItem item = new OrderItem();
                item.setPrice(productReq.getPrice());
                item.setQuantity(productReq.getQty());
                
                Product product = productRepository.findById(productReq.getId()).orElse(null);
                item.setProduct(product);
                
                order.addItem(item);
            }
        }

        return orderRepository.save(order);
    }

    public java.util.List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    @Transactional
    public Order updateOrderStatus(Long id, String status) {
        Order order = orderRepository.findById(id).orElseThrow(() -> new RuntimeException("Order not found"));
        order.setStatus(status);
        return orderRepository.save(order);
    }
}
