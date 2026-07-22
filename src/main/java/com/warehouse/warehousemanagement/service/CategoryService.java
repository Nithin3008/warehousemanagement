package com.warehouse.warehousemanagement.service;

import com.warehouse.warehousemanagement.dto.CategoryRequest;
import com.warehouse.warehousemanagement.dto.CategoryResponse;
import com.warehouse.warehousemanagement.entity.Category;

import java.util.List;

public interface CategoryService {

    CategoryResponse createCategory(CategoryRequest category);

    List<CategoryResponse> getAllCategories();

    CategoryResponse getCategoryById(Long id);

    CategoryResponse updateCategory(Long id, CategoryRequest category);

    void deleteCategory(Long id);
}
