package com.shop.nearshopmap.repository;

import com.shop.nearshopmap.model.Order;
import com.shop.nearshopmap.model.OrderItem;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OrderItemRepository extends JpaRepository<OrderItem, Long> {

    // Fetch all items for a specific order
    List<OrderItem> findByOrder(Order order);
}
