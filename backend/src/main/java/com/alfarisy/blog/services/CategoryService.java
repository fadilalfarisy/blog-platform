package com.alfarisy.blog.services;

import com.alfarisy.blog.domain.entities.Category;

import java.util.List;
import java.util.UUID;

public interface CategoryService {
    List<Category> listCategories();
    Category getCategoryById(UUID id);
    Category createCategories(Category category);
    void deleteCategories(UUID id);
}
