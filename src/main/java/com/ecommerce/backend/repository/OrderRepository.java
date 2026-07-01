package com.ecommerce.backend.repository;

import com.ecommerce.backend.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {

    // Remember the N+1 problem we discussed earlier? 
    // If we want to fetch orders AND the users who made them at the same time,
    // we use a custom JPQL query with "JOIN FETCH" to do it in one single database trip.
    @Query("SELECT o FROM Order o JOIN FETCH o.user")
    List<Order> findAllOrdersWithUsers();
}