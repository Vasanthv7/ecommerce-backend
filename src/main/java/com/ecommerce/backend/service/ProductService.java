package com.ecommerce.backend.service;

import com.ecommerce.backend.entity.Product;
import com.ecommerce.backend.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

// @Service tells Spring Boot: "This class contains business logic. Please manage it for me."
@Service
public class ProductService {

    private final ProductRepository productRepository;

    // This is Dependency Injection! Spring Boot automatically provides the ProductRepository here.
    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    // Business Logic: Save a new product
    public Product createProduct(Product product) {
        // Here, we could add rules like: if (product.getPrice() < 0) throw error.
        // For now, we just pass it to the repository to save.
        return productRepository.save(product);
    }

    // Business Logic: Fetch all products
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    // Business Logic: Fetch a single product by its ID
    public Optional<Product> getProductById(Long id) {
        return productRepository.findById(id);
    }

    // Business Logic: Delete a product
    public void deleteProduct(Long id) {
        productRepository.deleteById(id);
    }
}