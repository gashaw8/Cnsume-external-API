package com.example.demo.service;

import com.example.demo.client.ExternalApiClient;
import com.example.demo.dto.CategoryDto;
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
}
