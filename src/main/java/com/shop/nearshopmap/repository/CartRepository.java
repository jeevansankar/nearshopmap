package com.shop.nearshopmap.repository;

import com.shop.nearshopmap.model.CartItem;
import com.shop.nearshopmap.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CartRepository extends JpaRepository<CartItem, Long> {

    // Get all cart items of a specific user
    List<CartItem> findByUser(User user);

    // Delete all cart items of a user (used after placing order)
    void deleteByUser(User user);

    // Optional but useful: check if product already exists in cart
    CartItem findByUserAndProductId(User user, Long productId);
}
