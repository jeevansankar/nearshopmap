package com.shop.nearshopmap.service;

import com.shop.nearshopmap.model.Shop;
import com.shop.nearshopmap.repository.ShopRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ShopService {

    private final ShopRepository shopRepository;

    public ShopService(ShopRepository shopRepository) {
        this.shopRepository = shopRepository;
    }

    // ================= BASIC =================

    // 🔹 Get all shops
    public List<Shop> getAllShops() {
        return shopRepository.findAll();
    }

    // 🔹 Get shop by ID
    public Shop getShopById(Long id) {
        return shopRepository.findById(id).orElse(null);
    }

    // 🔹 Save or update shop ✅ FIXED
    public Shop saveShop(Shop shop) {
        return shopRepository.save(shop);
    }

    // ================= SEARCH =================

    // 🔍 Search shops by street / area / market
    public List<Shop> searchByStreet(String street) {
        return shopRepository.findByStreetContainingIgnoreCase(street);
    }

    // ================= BUSINESS LOGIC =================

    // 🔥 Top sale shops
    public List<Shop> getTopSalesShops() {
        return shopRepository.findByTopSaleTrue();
    }

    // 🟢 Open shops only
    public List<Shop> getOpenShops() {
        return shopRepository.findByOpenTrue();
    }

    // ⭐ Best open shops by rating
    public List<Shop> getBestRatedOpenShops() {
        return shopRepository.findByOpenTrueOrderByRatingDesc();
    }

    // 📍 Nearest open shops
    public List<Shop> getNearestOpenShops() {
        return shopRepository.findByOpenTrueOrderByDistanceAsc();
    }

    // 🧠 SMART MARKET LIST
    // Open first → Rating → Distance
    public List<Shop> getBestShops() {
        return shopRepository.findBestShops();
    }
}
