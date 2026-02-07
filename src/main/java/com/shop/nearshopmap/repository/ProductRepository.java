package com.shop.nearshopmap.repository;

import com.shop.nearshopmap.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long> {

    // 🔍 Search products (ALL shops combined)
    List<Product> findByNameContainingIgnoreCase(String name);

    // 🏷 Category filter
    List<Product> findByCategoryIgnoreCase(String category);

    // 🏪 All products of ONE shop
    List<Product> findByShop_Id(Long shopId);

    // 🏪 Products of ONE shop (A → Z)
    List<Product> findByShop_IdOrderByNameAsc(Long shopId);
}
