package com.alfarisy.blog.controllers;

import com.alfarisy.blog.domain.dtos.CategoryDto;
import com.alfarisy.blog.domain.dtos.CategoryRequest;
import com.alfarisy.blog.domain.entities.Category;
import com.alfarisy.blog.mappers.CategoryMapper;
import com.alfarisy.blog.services.CategoryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("api/v1/categories")
@RequiredArgsConstructor
public class CategoryController {
    private final CategoryService categoryService;
    private final CategoryMapper categoryMapper;

    @GetMapping
    public ResponseEntity<List<CategoryDto>> listCategories(){
        List<Category> categories = categoryService.listCategories();
        return ResponseEntity.ok(categories
                .stream()
                .map(categoryMapper::toDto)
                .toList());
    }

    @GetMapping("/{id}")
    public ResponseEntity<CategoryDto> getCategoryById(@PathVariable UUID id){
        Category category = categoryService.getCategoryById(id);
        return ResponseEntity.ok(categoryMapper.toDto(category));
    }

    @PostMapping
    public ResponseEntity<CategoryDto> createCategory(
            @Valid
            @RequestBody
            CategoryRequest categoryRequest){
        Category categoryEntity = categoryMapper.toEntity(categoryRequest);
        Category savedCategory = categoryService.createCategories(categoryEntity);
        return new ResponseEntity<>(
                categoryMapper.toDto(savedCategory),
                HttpStatus.CREATED
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCategory(@PathVariable UUID id){
        categoryService.deleteCategories(id);
        return ResponseEntity.noContent().build();
    }
}
