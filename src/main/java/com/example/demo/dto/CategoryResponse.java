package com.example.demo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@AllArgsConstructor
@Data
public class CategoryResponse {
    private String name;
    private String slug;
    private String description;
}
