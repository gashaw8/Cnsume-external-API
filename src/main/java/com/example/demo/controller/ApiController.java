package com.example.demo.controller;


import com.example.demo.dto.CategoryDto;
import com.example.demo.service.ExternalApiService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class ApiController {

    private final ExternalApiService apiService;

    @GetMapping("/categories")
    public List<CategoryDto> getFilteredCategories() {
        return apiService.getCategories();
    }
}

