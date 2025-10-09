package com.example.demo.dto;

import lombok.Builder;
import lombok.Data;
import java.util.List;

@Data
@Builder
public class ExternalCategoryResponse {
    private int count;
    private String next;
    private String previous;
    private List<ExternalCategoryItem> results;
}

