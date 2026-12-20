package com.example.categoryservice.models.services;

import com.example.categoryservice.models.dto.req.CreateCategoryRequest;
import com.example.categoryservice.models.dto.response.CategoryResponse;
import com.example.categoryservice.models.entities.Category;
import com.example.categoryservice.models.repositories.CategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryService {
    private final CategoryRepository categoryRepository;

    public List<CategoryResponse> findAll() {
        return categoryRepository.findAll(Sort.by("id")).stream()
                .map(this::toResponse)
                .toList();
    }

    public CategoryResponse create(CreateCategoryRequest request) {
        return toResponse(categoryRepository.save(new Category(request.name())));
    }

    private CategoryResponse toResponse(Category category) {
        return new CategoryResponse(category.getId(), category.getName());
    }
}
