package com.warehouse.warehousemanagement.controller;

import com.warehouse.warehousemanagement.dto.CategoryMapper;
import com.warehouse.warehousemanagement.dto.CategoryRequest;
import com.warehouse.warehousemanagement.dto.CategoryResponse;
import com.warehouse.warehousemanagement.entity.Category;
import com.warehouse.warehousemanagement.service.impl.CategoryServiceImpl;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/category")
@RequiredArgsConstructor
public class CategoryController {
    private final CategoryServiceImpl categoryService;

    @PostMapping
    public ResponseEntity<CategoryResponse> createCategory(@Valid @RequestBody  CategoryRequest newCategory){
        CategoryResponse createdCategory= categoryService.createCategory(newCategory);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdCategory);
    }

    @GetMapping
    public ResponseEntity<List<CategoryResponse>> getAllCategory() {
         List<CategoryResponse> allCategories = categoryService.getAllCategories();
         return ResponseEntity.ok(allCategories);
    }

    @GetMapping("/{id}")
    public ResponseEntity<CategoryResponse> getCategoryById(@PathVariable Long id) {
        CategoryResponse getCategory = categoryService.getCategoryById(id);
        return ResponseEntity.ok(getCategory);
    }

    @PutMapping("/{id}")
    public ResponseEntity<CategoryResponse> updateCategory (@PathVariable Long id,@Valid @RequestBody CategoryRequest updateCategory) {
        CategoryResponse updatedCategory = categoryService.updateCategory(id,updateCategory);
        return ResponseEntity.ok(updatedCategory);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCategory(@PathVariable Long id) {
        categoryService.deleteCategory(id);
        return ResponseEntity.noContent().build();
    }
}
