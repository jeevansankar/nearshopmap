package com.shop.nearshopmap.controller;

import com.shop.nearshopmap.model.CartItem;
import com.shop.nearshopmap.model.Product;
import com.shop.nearshopmap.model.Shop;
import com.shop.nearshopmap.model.User;
import com.shop.nearshopmap.service.CartService;
import com.shop.nearshopmap.service.ProductService;
import com.shop.nearshopmap.service.ShopService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class ProductController {

    private final ProductService productService;
    private final ShopService shopService;
    private final CartService cartService;

    public ProductController(ProductService productService,
                             ShopService shopService,
                             CartService cartService) {
        this.productService = productService;
        this.shopService = shopService;
        this.cartService = cartService;
    }

    // ================= PRODUCTS PAGE =================
    @GetMapping("/products")
    public String products(
            @RequestParam(required = false) String q,
            @RequestParam(required = false) String category,
            @RequestParam(required = false) Long shopId,
            Model model
    ) {

        // 🏪 SHOP → PRODUCTS
        if (shopId != null) {
            List<Product> products = productService.getProductsByShop(shopId);
            Shop shop = shopService.getShopById(shopId);

            model.addAttribute("products", products);
            model.addAttribute("shop", shop);
            return "shop-products";
        }

        // 🔍 SEARCH
        if (q != null && !q.isBlank()) {
            model.addAttribute("products", productService.searchProducts(q));
            return "products";
        }

        // 🏷 CATEGORY
        if (category != null && !category.isBlank()) {
            model.addAttribute(
                    "products",
                    productService.getProductsByCategory(category)
            );
            return "products";
        }

        // 🟢 ALL PRODUCTS
        model.addAttribute("products", productService.getAllProducts());
        return "products";
    }

    // ================= ADD TO CART =================
    @GetMapping("/cart/add")
    public String addToCart(@RequestParam Long productId) {

        Product product = productService.getProductById(productId);

        CartItem cartItem = new CartItem();
        cartItem.setProductName(product.getName());
        cartItem.setPrice(product.getPrice());
        cartItem.setQuantity(1);

        // ✅ REQUIRED FIELDS (CRITICAL FIX)
        cartItem.setProductId(product.getId());
        cartItem.setShopId(product.getShop().getId());

        // TEMP USER (login-safe)
        User user = new User();
        user.setId(1L);

        // ✅ CORRECT METHOD CALL (FIXES ERROR)
        cartService.addToCart(user, cartItem);

        return "redirect:/cart";
    }
}
