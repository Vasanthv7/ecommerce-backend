package com.ecommerce.backend.service;

import com.ecommerce.backend.entity.Order;
import com.ecommerce.backend.entity.OrderItem;
import com.ecommerce.backend.entity.Product;
import com.ecommerce.backend.entity.User;
import com.ecommerce.backend.repository.OrderRepository;
import com.ecommerce.backend.repository.ProductRepository;
import com.ecommerce.backend.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final ProductRepository productRepository;
    private final UserRepository userRepository;

    // Dependency Injection for all 3 repositories!
    public OrderService(OrderRepository orderRepository, ProductRepository productRepository, UserRepository userRepository) {
        this.orderRepository = orderRepository;
        this.productRepository = productRepository;
        this.userRepository = userRepository;
    }

    // @Transactional is the magic shield. If ANY line of code in this method fails, 
    // ALL database changes made inside this method are instantly cancelled.
    @Transactional
    public Order placeOrder(Long userId, Map<Long, Integer> productQuantities) {
        
        // 1. Find the user making the purchase
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found!"));

        // 2. Create the blank Order (Receipt)
        Order order = new Order();
        order.setUser(user);
        order.setStatus("COMPLETED"); // In a real app, this might start as "PENDING"
        
        List<OrderItem> orderItems = new ArrayList<>();

        // 3. Loop through every product the user wants to buy
        // The Map contains the Product ID as the Key, and the Quantity as the Value
        for (Map.Entry<Long, Integer> entry : productQuantities.entrySet()) {
            Long productId = entry.getKey();
            Integer quantityToBuy = entry.getValue();

            // Fetch the product
            Product product = productRepository.findById(productId)
                    .orElseThrow(() -> new RuntimeException("Product not found: " + productId));

            // 4. Business Logic: Check if we have enough in stock!
            if (product.getStockQuantity() < quantityToBuy) {
                throw new RuntimeException("Not enough stock for product: " + product.getName());
            }

            // 5. Deduct the stock
            product.setStockQuantity(product.getStockQuantity() - quantityToBuy);
            productRepository.save(product); // Update the product inventory

            // 6. Create the OrderItem (Line item on the receipt)
            OrderItem item = new OrderItem();
            item.setOrder(order);
            item.setProduct(product);
            item.setQuantity(quantityToBuy);
            item.setPriceAtPurchase(product.getPrice()); // Lock in the price!

            orderItems.add(item);
        }

        // 7. Attach all the items to the order and save the final receipt!
        order.setOrderItems(orderItems);
        return orderRepository.save(order);
    }
}