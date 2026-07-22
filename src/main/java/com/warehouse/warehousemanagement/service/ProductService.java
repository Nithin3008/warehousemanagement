package com.warehouse.warehousemanagement.service;


import com.warehouse.warehousemanagement.dto.ProductRequest;
import com.warehouse.warehousemanagement.dto.ProductResponse;

import java.util.List;

public interface ProductService {
    List<ProductResponse> getAllProducts();

    ProductResponse getProductById(Long Id);

    ProductResponse createProduct(ProductRequest newProduct);

    List<ProductResponse>getProductByCategory(Long categoryId);

    ProductResponse updateProduct(Long id, ProductRequest updateProductData);

    void deleteProduct(Long id);
}
