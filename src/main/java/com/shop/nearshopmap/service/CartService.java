package com.shop.nearshopmap.service;

import com.shop.nearshopmap.model.CartItem;
import com.shop.nearshopmap.model.User;
import com.shop.nearshopmap.repository.CartRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CartService {

    private final CartRepository cartRepository;

    public CartService(CartRepository cartRepository) {
        this.cartRepository = cartRepository;
    }

    /* =====================================================
       FALLBACK (OLD – SAFE)
       ===================================================== */
    public List<CartItem> getCartItems() {
        return cartRepository.findAll();
    }

    /* =====================================================
       USER BASED CART (MAIN)
       ===================================================== */
    public List<CartItem> getCartItemsByUser(User user) {
        return cartRepository.findByUser(user);
    }

    /* =====================================================
       FIND ITEM BY USER + PRODUCT
       (USED BY ADD TO CART)
       ===================================================== */
    public CartItem findByUserAndProductId(User user, Long productId) {
        return cartRepository.findByUserAndProductId(user, productId);
    }

    /* =====================================================
       SAVE / UPDATE CART ITEM
       ===================================================== */
    public void save(CartItem cartItem) {
        cartRepository.save(cartItem);
    }

    /* =====================================================
       ADD TO CART (SAFE LOGIC)
       ===================================================== */
    public void addToCart(User user, CartItem newItem) {

        CartItem existingItem =
                cartRepository.findByUserAndProductId(user, newItem.getProductId());

        if (existingItem != null) {
            existingItem.setQuantity(
                    existingItem.getQuantity() + newItem.getQuantity()
            );
            cartRepository.save(existingItem);
        } else {
            newItem.setUser(user);
            cartRepository.save(newItem);
        }
    }

    /* =====================================================
       CLEAR CART (AFTER ORDER)
       ===================================================== */
    public void clearCart(User user) {
        cartRepository.deleteByUser(user);
    }
}
