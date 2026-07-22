package com.warehouse.warehousemanagement.dto;

import com.warehouse.warehousemanagement.entity.Product;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ProductMapper {

    Product toEntity(ProductRequest request);

    @Mapping(source = "category.name", target = "categoryName")
    @Mapping(source = "suppliers.name", target = "supplierName")
    ProductResponse toResponse(Product entity);

    @Mapping(source = "category.name", target = "categoryName")
    @Mapping(source = "suppliers.name", target = "supplierName")
    List<ProductResponse> toResponseList(List<Product> responseList);

    void updateProductFromRequest(ProductRequest request, @MappingTarget Product product);

}
