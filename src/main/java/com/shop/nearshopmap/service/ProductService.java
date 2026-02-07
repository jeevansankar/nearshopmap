package com.shop.nearshopmap.service;

import com.shop.nearshopmap.model.Product;
import com.shop.nearshopmap.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    // ================= BASIC =================

    // 🔹 Get all products
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    // 🔹 Get product by ID
    public Product getProductById(Long id) {
        return productRepository.findById(id).orElse(null);
    }

    // 🔹 Save / update product
    public Product saveProduct(Product product) {
        return productRepository.save(product);
    }

    // ================= SHOP BASED =================

    // 🏪 All products of ONE shop
    public List<Product> getProductsByShop(Long shopId) {
        return productRepository.findByShop_Id(shopId);
    }

    // 🏪 Products of ONE shop (A → Z)
    public List<Product> getProductsByShopOrdered(Long shopId) {
        return productRepository.findByShop_IdOrderByNameAsc(shopId);
    }

    // ================= SEARCH & FILTER =================

    // 🔍 Search product by name (all shops)
    public List<Product> searchProducts(String name) {
        return productRepository.findByNameContainingIgnoreCase(name);
    }

    // 🏷 Filter by category
    public List<Product> getProductsByCategory(String category) {
        return productRepository.findByCategoryIgnoreCase(category);
    }
}
