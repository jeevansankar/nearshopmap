package com.shop.nearshopmap.controller;

import com.shop.nearshopmap.model.Product;
import com.shop.nearshopmap.model.Shop;
import com.shop.nearshopmap.service.ProductService;
import com.shop.nearshopmap.service.ShopService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class ShopController {

    private final ShopService shopService;
    private final ProductService productService;

    public ShopController(ShopService shopService, ProductService productService) {
        this.shopService = shopService;
        this.productService = productService;
    }

    /**
     * =========================
     * 🏪 SHOPS LIST PAGE
     * =========================
     * URL: /shops
     * - No search → show best shops
     * - With search → filter by street / area
     */
    @GetMapping("/shops")
    public String shops(
            @RequestParam(name = "street", required = false) String street,
            Model model) {

        List<Shop> shops;

        // 🔍 If no search → best shops
        if (street == null || street.trim().isEmpty()) {
            shops = shopService.getBestShops();
        }
        // 🔎 Search by street / area
        else {
            shops = shopService.searchByStreet(street);
        }

        model.addAttribute("shops", shops);
        model.addAttribute("selectedStreet", street);

        return "shops"; // shops.html
    }

    /**
     * =========================
     * 🛒 SHOP → PRODUCTS PAGE
     * =========================
     * URL: /shop-products?shopId=1
     * - Shows selected shop details
     * - Shows ONLY products of that shop
     */
    @GetMapping("/shop-products")
    public String shopProducts(
            @RequestParam("shopId") Long shopId,
            Model model) {

        // 🏪 Get shop details
        Shop shop = shopService.getShopById(shopId);

        // 🛍 Get products of this shop (A → Z)
        List<Product> products =
                productService.getProductsByShopOrdered(shopId);

        model.addAttribute("shop", shop);
        model.addAttribute("products", products);

        return "shop-products"; // shop-products.html
    }
}
