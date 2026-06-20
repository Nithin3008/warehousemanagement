package com.warehouse.warehousemanagement.service.impl;

import com.warehouse.warehousemanagement.entity.Category;
import com.warehouse.warehousemanagement.exception.DuplicateResourceException;
import com.warehouse.warehousemanagement.exception.ResourceNotFoundException;
import com.warehouse.warehousemanagement.repository.CategoryRepo;
import com.warehouse.warehousemanagement.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepo categoryRepo;

    @Override
    public Category createCategory(Category category) {
        if (categoryRepo.existsByName(category.getName()))
            throw new DuplicateResourceException("Category already exists");
        return categoryRepo.save(category);
    }

    @Override
    public List<Category> getAllCategories() {
        return categoryRepo.findAll();
    }

    @Override
    public Category getCategoryById(Long id) {
        return categoryRepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Category Doesn't found"));
        // when using .orElseThrow we don't need optional class or function
//        orElseThrow() already unwraps the Optional and returns Category directly — so storing it in Optional<Category> is wrong!
    }

    @Override
    public Category updateCategory(Long id, Category category) {
        Category updateCategory = categoryRepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Category Doesn't found"));
        updateCategory.setName(category.getName());
        updateCategory.setDescription(category.getDescription());
        categoryRepo.save(updateCategory);
        return updateCategory;
    }

    @Override
    public void deleteCategory(Long id) {
        categoryRepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Category Doesn't found"));
        categoryRepo.deleteById(id);
    }
}
