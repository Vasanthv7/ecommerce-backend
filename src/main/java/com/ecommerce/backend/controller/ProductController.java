package com.ecommerce.backend.controller;

import com.ecommerce.backend.entity.Product;
import com.ecommerce.backend.service.ProductService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@CrossOrigin(origins = "*")

// @RestController tells Spring: "This is a Waiter. Listen for internet requests and return JSON."
@RestController
// @RequestMapping means every URL in this class will start with "http://localhost:8080/api/products"
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService productService;

    // Dependency Injection: Handing the Waiter a direct line to the Chef
    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    // CREATE: When a POST request comes to /api/products, run this method.
    // @RequestBody tells Spring to convert the incoming JSON into a Java Product object.
    @PostMapping
    public ResponseEntity<Product> createProduct(@RequestBody Product product) {
        Product savedProduct = productService.createProduct(product);
        return ResponseEntity.ok(savedProduct);
    }

    // READ ALL: When a GET request comes to /api/products, run this method.
    @GetMapping
    public ResponseEntity<List<Product>> getAllProducts() {
        List<Product> products = productService.getAllProducts();
        return ResponseEntity.ok(products);
    }

    // READ ONE: When a GET request comes to /api/products/1, run this method.
    // @PathVariable extracts the "1" from the URL so we can use it as the ID.
    @GetMapping("/{id}")
    public ResponseEntity<Product> getProductById(@PathVariable Long id) {
        return productService.getProductById(id)
                // If found, return 200 OK with the product.
                .map(ResponseEntity::ok)
                // If not found, return a 404 Not Found error.
                .orElse(ResponseEntity.notFound().build());
    }

    // DELETE: When a DELETE request comes to /api/products/1, run this method.
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProduct(@PathVariable Long id) {
        productService.deleteProduct(id);
        return ResponseEntity.noContent().build();
    }
}