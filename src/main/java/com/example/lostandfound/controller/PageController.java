package com.example.lostandfound.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Controller
public class PageController {

    @GetMapping("/")
    public String index() {
        return "index";
    }

    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }

    @GetMapping("/register")
    public String registerPage() {
        return "register";
    }

    @GetMapping("/admin-dashboard")
    public String adminDashboard() {
        return "admin-dashboard";
    }

    @GetMapping("/found-items")
    public String foundItems() {
        return "found-items";
    }

    @GetMapping("/lost-items")
    public String lostItems() {
        return "lost-items";
    }

    // Item details page
    @GetMapping("/items/{id}")
    public String itemDetails(@PathVariable Long id) {
        return "item-details";
    }

    // Item form (edit existing)
    @GetMapping("/admin/items/edit/{id}")
    public String editItemForm(@PathVariable Long id) {
        return "item-form";
    }
}
