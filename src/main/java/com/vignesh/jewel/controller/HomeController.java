package com.vignesh.jewel.controller;

import com.vignesh.jewel.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @Autowired
    private ProductService service;

    @GetMapping("/")
    public String home(Model model) {

        model.addAttribute(
                "products",
                service.getLatestProducts()
                        .stream()
                        .limit(4)
                        .toList()
        );
        model.addAttribute(
                "rakhis",
                service.getProductsByCategory("Rakhi")
                        .stream()
                        .limit(4)
                        .toList()
        );

        return "index";
    }
}