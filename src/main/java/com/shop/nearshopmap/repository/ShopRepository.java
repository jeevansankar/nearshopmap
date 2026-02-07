package com.shop.nearshopmap.repository;

import com.shop.nearshopmap.model.Shop;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface ShopRepository extends JpaRepository<Shop, Long> {

    // 🔍 Search shops by street / area / market (partial match)
    List<Shop> findByStreetContainingIgnoreCase(String street);

    // 🔥 Top sale shops
    List<Shop> findByTopSaleTrue();

    // 🟢 Open shops only
    List<Shop> findByOpenTrue();

    // ⭐ Open shops sorted by rating (best first)
    List<Shop> findByOpenTrueOrderByRatingDesc();

    // 📍 Open shops sorted by nearest distance
    List<Shop> findByOpenTrueOrderByDistanceAsc();

    // 🧠 SMART MARKET QUERY
    // Open shops first → then rating → then distance
    @Query("""
        SELECT s FROM Shop s
        ORDER BY 
          s.open DESC,
          s.rating DESC,
          s.distance ASC
    """)
    List<Shop> findBestShops();
}
