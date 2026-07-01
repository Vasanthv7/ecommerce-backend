package com.ecommerce.backend.repository;

import com.ecommerce.backend.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

// @Repository tells Spring Boot that this interface is used to talk to the database.
@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    // By simply extending JpaRepository, we instantly get access to methods like:
    // save(), findById(), findAll(), deleteById(), etc. 
    // We don't have to write a single line of SQL!
}