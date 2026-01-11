package com.example.lostandfound.controller;

import com.example.lostandfound.dto.ItemRequest;
import com.example.lostandfound.repository.CategoryRepository;
import com.example.lostandfound.service.ItemService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.security.core.Authentication;
import org.springframework.ui.Model;

@Controller
@RequiredArgsConstructor
public class ItemPageController {
    private final ItemService itemService;
    private final CategoryRepository categoryRepository;

    @GetMapping("/items/new")
    public String showItemForm(Model model) {
        model.addAttribute("itemRequest", new ItemRequest());
        model.addAttribute("categories", categoryRepository.findAll());
        return "item-form";

    }

    @PostMapping("/items/save")
    public String saveItem(@ModelAttribute ItemRequest itemRequest,
                           Authentication authentication) {

        itemService.createFromRequest(itemRequest, authentication.getName());
        return "redirect:/";
    }
}
