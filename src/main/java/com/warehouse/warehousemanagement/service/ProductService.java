package com.warehouse.warehousemanagement.service;


import com.warehouse.warehousemanagement.entity.Product;

import java.util.List;

public interface ProductService {
    List<Product> getAllProducts();

    Product getProductById(Long Id);

    Product createProduct(Product newProduct);

    List<Product>getProductByCategory(Long categoryId);

    Product updateProduct(Long id, Product updateProductData);

    void deleteProduct(Long id);
}
