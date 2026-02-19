package com.eighti.training.backend.repository;

import com.eighti.training.backend.model.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository
        extends JpaRepository<Category, Long> {
}
