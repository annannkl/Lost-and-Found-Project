package com.example.lostandfound.dto;

import com.example.lostandfound.model.Role;
import lombok.Data;

@Data
public class UserResponse {
    private Long id;
    private String username;
    private String email;
    private Role role;
}