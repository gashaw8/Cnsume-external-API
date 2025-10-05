package com.example.demo.dto;


import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.Date;

@Data
@AllArgsConstructor
public class CategoryDto {
    private String name;
    private String slug;
    private String description;
}
