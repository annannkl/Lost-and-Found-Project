package com.example.lostandfound.dto;

import lombok.Data;

import java.time.LocalDate;

@Data
public class ItemResponse {
    private Long id;
    private String title;
    private String description;
    private String location;
    private String status;
    private LocalDate dateLostOrFound;
    private String categoryName;    // send category name instead of full object
    private String reportedByUsername; // send username instead of full User object
}
