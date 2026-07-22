package com.warehouse.warehousemanagement.dto;

import com.warehouse.warehousemanagement.entity.Category;

public class CategoryMapper {

    public static Category toEntity(CategoryRequest request){
        return Category.builder()
                .name(request.getName())
                .description(request.getDescription())
                .build();
    }
    public static CategoryResponse toResponse(Category entity){
        return CategoryResponse.builder()
                .id(entity.getId())
                .name(entity.getName())
                .description(entity.getDescription())
                .createdAt(entity.getCreatedAt())
                .build();
    }
}
