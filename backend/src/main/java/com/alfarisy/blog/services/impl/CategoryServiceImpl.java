package com.alfarisy.blog.services.impl;

import com.alfarisy.blog.domain.entities.Category;
import com.alfarisy.blog.repositories.CategoryRepository;
import com.alfarisy.blog.services.CategoryService;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;


@Service
@RequiredArgsConstructor
@Transactional
public class CategoryServiceImpl implements CategoryService {
    private final CategoryRepository categoryRepository;

    @Override
    public List<Category> listCategories(){
        return categoryRepository.findAllWithPostCount();
    }

    @Override
    public Category getCategoryById(UUID id){
        return categoryRepository
                .findById(id)
                .orElseThrow(()-> new EntityNotFoundException("Category not found with id: " + id));
    }

    @Override
    @Transactional
    public Category createCategories(Category category){
        if(categoryRepository.existsByNameIgnoreCase(category.getName())){
            throw new IllegalArgumentException("Category already exists with name" + category.getName());
        }
        return categoryRepository.save(category);
    }

    @Override
    @Transactional
    public void deleteCategories(UUID id){
        Category category = getCategoryById(id);

        if(!category.getPosts().isEmpty()){
            throw new IllegalStateException(
                    "Cannot delete category " + category.getName() + ", It has associated posts."
            );
        }

        categoryRepository.deleteById(id);
    }


}
