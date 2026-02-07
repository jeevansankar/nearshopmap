package com.shop.nearshopmap.controller;

import com.shop.nearshopmap.service.ShopService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    private final ShopService shopService;

    public HomeController(ShopService shopService) {
        this.shopService = shopService;
    }

    @GetMapping({"/", "/home"})
    public String home(Model model) {

        // Show top-sale shops on home page
        model.addAttribute("topSales", shopService.getTopSalesShops());

        return "index"; // index.html
    }
}
