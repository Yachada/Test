package com.eighti.training.backend.dto;

import com.eighti.training.backend.model.Category;

public class CategoryResponse {

    private Long id;
    private String name;

    public CategoryResponse(Long id, String name) {
        this.id = id;
        this.name = name;
    }

    public static CategoryResponse from(Category category) {
        return new CategoryResponse(
                category.getId(),
                category.getName()
        );
    }

    public Long getId() { return id; }
    public String getName() { return name; }
}
