package com.shop.nearshopmap.controller;

import com.shop.nearshopmap.model.Order;
import com.shop.nearshopmap.model.User;
import com.shop.nearshopmap.service.OrderService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import java.security.Principal;
import java.util.List;

@Controller
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    /**
     * View my orders
     */
    @GetMapping("/orders")
    public String viewOrders(Model model, Principal principal) {

        // TEMP user handling (will not break future login)
        User user = new User();
        user.setId(1L);

        List<Order> orders = orderService.getOrdersByUser(user);
        model.addAttribute("orders", orders);

        return "orders"; // orders.html
    }

    /**
     * Place order from cart
     */
    @PostMapping("/place-order")
    public String placeOrder(Principal principal) {

        // TEMP user handling
        User user = new User();
        user.setId(1L);

        orderService.placeOrder(user);

        return "redirect:/orders";
    }
}
