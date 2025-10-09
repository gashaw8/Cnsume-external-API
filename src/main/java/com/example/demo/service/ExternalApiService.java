package com.example.demo.service;

import com.example.demo.client.ExternalApiClient;
import com.example.demo.dto.CategoryDto;
import com.example.demo.dto.CategoryResponse;
import com.example.demo.dto.ExternalCategoryResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ExternalApiService  {

    private final ExternalApiClient externalApiClient;

    public List<CategoryDto> getCategories() {
        return externalApiClient.fetchCategories().block(); // Blocking call — for non-reactive controller
    }
    public CategoryResponse postCategory(CategoryDto request) {
        return externalApiClient.postCategory(request).block(); // Blocking call — for non-reactive controller
    }
}
