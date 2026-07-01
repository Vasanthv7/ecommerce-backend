package com.ecommerce.backend.controller;

import com.ecommerce.backend.entity.Order;
import com.ecommerce.backend.service.OrderService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    // A simple DTO (Data Transfer Object) to catch the incoming JSON request
    public static class CheckoutRequest {
        private Long userId;
        private Map<Long, Integer> productQuantities; // Maps Product ID to Quantity

        // Getters and Setters
        public Long getUserId() { return userId; }
        public void setUserId(Long userId) { this.userId = userId; }
        public Map<Long, Integer> getProductQuantities() { return productQuantities; }
        public void setProductQuantities(Map<Long, Integer> productQuantities) { this.productQuantities = productQuantities; }
    }

    // POST request to trigger the checkout process
    @PostMapping("/checkout")
    public ResponseEntity<Order> checkout(@RequestBody CheckoutRequest request) {
        // We pass the data from the DTO directly to our Chef (OrderService)
        Order order = orderService.placeOrder(request.getUserId(), request.getProductQuantities());
        return ResponseEntity.ok(order);
    }
}