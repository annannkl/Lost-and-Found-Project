package com.example.lostandfound.util;

import com.example.lostandfound.dto.*;
import com.example.lostandfound.model.*;

public class MapperUtils {

    // User entity -> UserResponse DTO
    public static UserResponse toUserResponse(User user) {
        if (user == null) return null;
        UserResponse dto = new UserResponse();
        dto.setId(user.getId());
        dto.setUsername(user.getUsername());
        dto.setEmail(user.getEmail());
        dto.setRole(user.getRole()); // set enum directly
        return dto;
    }

    // User registration DTO -> User entity
    public static User toUserEntity(RegisterRequest request) {
        if (request == null) return null;
        User user = new User();
        user.setUsername(request.getUsername());
        user.setEmail(request.getEmail());
        user.setPassword(request.getPassword()); // encode in service
        return user;
    }

    // Item entity -> ItemResponse DTO
    public static ItemResponse toItemResponse(Item item) {
        if (item == null) return null;
        ItemResponse dto = new ItemResponse();
        dto.setId(item.getId());
        dto.setTitle(item.getTitle());
        dto.setDescription(item.getDescription());
        dto.setLocation(item.getLocation());
        dto.setStatus(item.getStatus());
        dto.setDateLostOrFound(item.getDateLostOrFound());
        dto.setCategoryName(item.getCategory() != null ? item.getCategory().getName() : null);
        dto.setReportedByUsername(item.getReportedBy() != null ? item.getReportedBy().getUsername() : null);
        return dto;
    }

    // ItemRequest DTO -> Item entity
    public static Item toItemEntity(ItemRequest request, Category category, User user) {
        if (request == null) return null;
        Item item = new Item();
        item.setTitle(request.getTitle());
        item.setDescription(request.getDescription());
        item.setLocation(request.getLocation());
        item.setStatus(request.getStatus());
        item.setDateLostOrFound(request.getDateLostOrFound());
        item.setCategory(category);   // link category entity
        item.setReportedBy(user);     // link user entity
        return item;
    }
}
