package com.shop.nearshopmap.repository;

import com.shop.nearshopmap.model.Order;
import com.shop.nearshopmap.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Long> {

    // Get all orders of a specific user
    List<Order> findByUser(User user);
}
