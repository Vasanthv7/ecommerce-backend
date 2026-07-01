package com.ecommerce.backend.repository;

import com.ecommerce.backend.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    
    // Spring Data JPA magic: It reads "findByEmail" and automatically 
    // creates the query: SELECT * FROM users WHERE email = ?
    // We wrap it in 'Optional' because the user might not exist!
    Optional<User> findByEmail(String email);
}