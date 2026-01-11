package com.example.lostandfound.controller;

import com.example.lostandfound.dto.ItemRequest;
import com.example.lostandfound.model.Category;
import com.example.lostandfound.model.Item;
import com.example.lostandfound.model.User;
import com.example.lostandfound.service.ItemService;
import com.example.lostandfound.service.UserService;
import com.example.lostandfound.repository.CategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/items")
@RequiredArgsConstructor
public class ItemController {

    private final ItemService itemService;
    private final UserService userService;
    private final CategoryRepository categoryRepository;

    @PostMapping("/add")
    public ResponseEntity<Item> addItem(@RequestBody ItemRequest request) {
        User user = userService.findByUsername("demoUser").orElseThrow(); // placeholder
        Category category = categoryRepository.findById(request.getCategoryId())
                .orElseThrow();

        Item item = Item.builder()
                .title(request.getTitle())
                .description(request.getDescription())
                .location(request.getLocation())
                .status(request.getStatus())
                .dateLostOrFound(request.getDateLostOrFound())
                .reportedBy(user)
                .category(category)
                .build();

        return ResponseEntity.ok(itemService.addItem(item));
    }

    @GetMapping("/all")
    public ResponseEntity<List<Item>> getAllItems() {
        return ResponseEntity.ok(itemService.getAllItems());
    }

    @GetMapping("/category/{name}")
    public ResponseEntity<List<Item>> getItemsByCategory(@PathVariable String name) {
        return ResponseEntity.ok(itemService.getItemsByCategory(name));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteItem(@PathVariable Long id) {
        itemService.deleteItem(id);
        return ResponseEntity.ok("Item deleted successfully");
    }
}
