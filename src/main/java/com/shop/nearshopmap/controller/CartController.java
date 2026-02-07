package com.shop.nearshopmap.controller;

import com.shop.nearshopmap.model.CartItem;
import com.shop.nearshopmap.model.Product;
import com.shop.nearshopmap.model.User;
import com.shop.nearshopmap.service.CartService;
import com.shop.nearshopmap.repository.ProductRepository;
import com.shop.nearshopmap.repository.UserRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class CartController {

    private final CartService cartService;
    private final UserRepository userRepository;
    private final ProductRepository productRepository;

    public CartController(CartService cartService,
                          UserRepository userRepository,
                          ProductRepository productRepository) {
        this.cartService = cartService;
        this.userRepository = userRepository;
        this.productRepository = productRepository;
    }

    /* =====================================================
       ADD TO CART  ✅ FIXES YOUR ERROR
       URL  : POST /cart/add
       FROM : shop-products.html ADD button
       ===================================================== */
    @PostMapping("/cart/add")
    public String addToCart(@RequestParam("productId") Long productId) {

        // TEMP USER (until login system)
        User user = userRepository.findById(1L)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        // Check if product already in cart
        CartItem cartItem = cartService.findByUserAndProductId(user, productId);

        if (cartItem != null) {
            // Increase quantity
            cartItem.setQuantity(cartItem.getQuantity() + 1);
        } else {
            // New cart item
            cartItem = new CartItem();
            cartItem.setUser(user);
            cartItem.setProductId(product.getId());
            cartItem.setShopId(product.getShop().getId());
            cartItem.setProductName(product.getName());
            cartItem.setPrice(product.getPrice());
            cartItem.setQuantity(1);
        }

        cartService.save(cartItem);

        // Redirect to cart page
        return "redirect:/cart";
    }

    /* =====================================================
       CART PAGE (EXISTING – UNTOUCHED)
       ===================================================== */
    @GetMapping("/cart")
    public String viewCart(Model model) {

        User user = userRepository.findById(1L).orElse(null);

        List<CartItem> cartItems;

        if (user != null) {
            cartItems = cartService.getCartItemsByUser(user);
        } else {
            cartItems = cartService.getCartItems();
        }

        model.addAttribute("cartItems", cartItems);
        model.addAttribute("totalItems", cartItems.size());

        return "cart"; // cart.html
    }
}
