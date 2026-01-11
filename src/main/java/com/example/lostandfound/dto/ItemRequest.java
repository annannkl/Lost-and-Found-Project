package com.example.lostandfound.dto;

import lombok.Data;

import java.time.LocalDate;

@Data
public class ItemRequest {
    private Long id;
    private String title;
    private String description;
    private String location;
    private String status;
    private Long categoryId;
    private LocalDate dateLostOrFound;
}
