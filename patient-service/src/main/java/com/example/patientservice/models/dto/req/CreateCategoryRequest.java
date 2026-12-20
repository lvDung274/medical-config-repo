package com.example.categoryservice.models.dto.req;

import com.example.categoryservice.models.entities.Category;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CreateCategoryRequest(
        @NotBlank(message = "Tên danh mục không được để trống")
        @Size( message = "Tên danh mục tối đa {max} ký tự")
        String name
) {
    public CreateCategoryRequest {
        if (name != null) {
            name = name.strip();
        }
    }
}
