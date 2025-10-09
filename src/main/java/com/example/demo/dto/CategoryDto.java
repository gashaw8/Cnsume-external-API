package com.example.demo.dto;


import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;


@Data
@AllArgsConstructor
public class CategoryDto {

    @NotBlank(message = "name is mandatory")
    private String name;

    @NotBlank(message = "slug is mandatory")
    private String slug;

    private String description;
}
