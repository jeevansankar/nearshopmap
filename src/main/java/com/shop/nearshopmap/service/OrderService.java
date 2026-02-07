package com.shop.nearshopmap.service;

import com.shop.nearshopmap.model.CartItem;
import com.shop.nearshopmap.model.Order;
import com.shop.nearshopmap.model.OrderItem;
import com.shop.nearshopmap.model.User;
import com.shop.nearshopmap.repository.CartRepository;
import com.shop.nearshopmap.repository.OrderItemRepository;
import com.shop.nearshopmap.repository.OrderRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final OrderItemRepository orderItemRepository;
    private final CartRepository cartRepository;

    public OrderService(OrderRepository orderRepository,
                        OrderItemRepository orderItemRepository,
                        CartRepository cartRepository) {
        this.orderRepository = orderRepository;
        this.orderItemRepository = orderItemRepository;
        this.cartRepository = cartRepository;
    }

    /**
     * Convert cart items into an order
     */
    @Transactional
    public Order placeOrder(User user) {

        List<CartItem> cartItems = cartRepository.findAll();

        if (cartItems.isEmpty()) {
            throw new RuntimeException("Cart is empty");
        }

        // Create order
        Order order = new Order();
        order.setUser(user);

        double totalAmount = 0;
        for (CartItem item : cartItems) {
            totalAmount += item.getPrice() * item.getQuantity();
        }
        order.setTotalAmount(totalAmount);

        Order savedOrder = orderRepository.save(order);

        // Convert cart items → order items
        for (CartItem cartItem : cartItems) {

            OrderItem orderItem = new OrderItem();
            orderItem.setOrder(savedOrder);
            orderItem.setProductId(cartItem.getId());
            orderItem.setProductName(cartItem.getProductName());
            orderItem.setPrice(cartItem.getPrice());
            orderItem.setQuantity(cartItem.getQuantity());

            orderItemRepository.save(orderItem);
        }

        // Clear cart after placing order
        cartRepository.deleteAll();

        return savedOrder;
    }

    /**
     * Get orders of a user
     */
    public List<Order> getOrdersByUser(User user) {
        return orderRepository.findByUser(user);
    }

    /**
     * Get items of an order
     */
    public List<OrderItem> getOrderItems(Order order) {
        return orderItemRepository.findByOrder(order);
    }
}
