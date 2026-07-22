package com.warehouse.warehousemanagement.service.impl;

import com.warehouse.warehousemanagement.dto.CategoryMapper;
import com.warehouse.warehousemanagement.dto.CategoryRequest;
import com.warehouse.warehousemanagement.dto.CategoryResponse;
import com.warehouse.warehousemanagement.entity.Category;
import com.warehouse.warehousemanagement.exception.DuplicateResourceException;
import com.warehouse.warehousemanagement.exception.ResourceNotFoundException;
import com.warehouse.warehousemanagement.repository.CategoryRepo;
import com.warehouse.warehousemanagement.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepo categoryRepo;

    @Override
    public CategoryResponse createCategory(CategoryRequest category) {
        if (categoryRepo.existsByName(category.getName()))
            throw new DuplicateResourceException("Category already exists");
        Category newCategory = CategoryMapper.toEntity(category);
        return CategoryMapper.toResponse(categoryRepo.save(newCategory));
    }

    @Override
    public List<CategoryResponse> getAllCategories() {
        return categoryRepo.findAll().stream().map(CategoryMapper::toResponse).toList();
    }

    @Override
    public CategoryResponse getCategoryById(Long id) {
        return CategoryMapper.toResponse(categoryRepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Category Doesn't found")));
        // when using .orElseThrow we don't need optional class or function
//        orElseThrow() already unwraps the Optional and returns Category directly — so storing it in Optional<Category> is wrong!
    }

    @Override
    public CategoryResponse updateCategory(Long id, CategoryRequest category) {
        Category updateCategory = categoryRepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Category Doesn't found"));
        updateCategory.setName(category.getName());
        updateCategory.setDescription(category.getDescription());
        categoryRepo.save(updateCategory);
        return CategoryMapper.toResponse(updateCategory);
    }

    @Override
    public void deleteCategory(Long id) {
        categoryRepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Category Doesn't found"));
        categoryRepo.deleteById(id);
    }
}
