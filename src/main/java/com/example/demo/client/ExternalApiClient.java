package com.example.demo.client;

import com.example.demo.dto.CategoryDto;
import com.example.demo.dto.CategoryResponse;
import com.example.demo.dto.ExternalCategoryResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.util.List;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class ExternalApiClient  {

    private final WebClient webClient;

    @Value("${external.api.url}")
    private String externalApiUrl;

    public Mono<List<CategoryDto>> fetchCategories() {
        return webClient.get()
                .uri(externalApiUrl)
                .retrieve()
                .bodyToMono(ExternalCategoryResponse.class)
                .map(response -> response.getResults().stream()
                        .map(item -> new CategoryDto(
                                item.getName(),
                                item.getSlug(),
                                item.getDescription()
                        ))
                        .collect(Collectors.toList()));
    }

    public Mono<CategoryResponse> postCategory(CategoryDto request) {

        return webClient.post()
                .uri(externalApiUrl)
                .bodyValue(request)
                .retrieve()
                .onStatus(HttpStatusCode::isError, clientResponse ->
                        Mono.error(new RuntimeException("External API returned an error"))
                )
                .bodyToMono(CategoryResponse.class);

    }
}

