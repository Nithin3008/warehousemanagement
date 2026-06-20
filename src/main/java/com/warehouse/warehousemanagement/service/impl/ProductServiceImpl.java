package com.warehouse.warehousemanagement.service.impl;

import com.warehouse.warehousemanagement.entity.Category;
import com.warehouse.warehousemanagement.entity.Product;
import com.warehouse.warehousemanagement.entity.Supplier;
import com.warehouse.warehousemanagement.exception.DuplicateResourceException;
import com.warehouse.warehousemanagement.exception.ResourceNotFoundException;
import com.warehouse.warehousemanagement.repository.CategoryRepo;
import com.warehouse.warehousemanagement.repository.ProductRepo;
import com.warehouse.warehousemanagement.repository.SupplierRepo;
import com.warehouse.warehousemanagement.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepo productRepo;
    private final CategoryRepo categoryRepo;
    private final SupplierRepo supplierRepo;

    @Override
    public List<Product> getAllProducts() {
        return productRepo.findAll();
    }

    @Override
    public Product getProductById(Long id) {
        return productRepo.findById(id).orElseThrow(()->new ResourceNotFoundException("Product not found"));
    }

    @Override
    public Product createProduct(Product newProduct) {
        if(productRepo.existsBySku(newProduct.getSku()))
            throw new DuplicateResourceException("Sku exists");
        Category category = categoryRepo.findById(newProduct.getCategory().getId()).orElseThrow(()->new ResourceNotFoundException("Category Does not exist"));
        Supplier supplier =supplierRepo.findById(newProduct.getSuppliers().getId()).orElseThrow(()->new ResourceNotFoundException("Supplier Does not exist"));
        newProduct.setCategory(category);
        newProduct.setSuppliers(supplier);
        return productRepo.save(newProduct);
    }

    @Override
    public List<Product> getProductByCategory(Long categoryId) {
        categoryRepo.findById(categoryId).orElseThrow(()->new ResourceNotFoundException("Category not found"));
        return productRepo.findByCategoryId(categoryId);
    }

    @Override
    public Product updateProduct(Long id, Product updateProductData) {
        Product getProduct =productRepo.findById(id).orElseThrow(()->new ResourceNotFoundException("Product not found"));
        categoryRepo.findById(updateProductData.getCategory().getId()).orElseThrow(()->new ResourceNotFoundException("Category Does not exist"));
        supplierRepo.findById(updateProductData.getSuppliers().getId()).orElseThrow(()->new ResourceNotFoundException("Supplier Does not exist"));
        getProduct.setName(updateProductData.getName());
        getProduct.setCategory(updateProductData.getCategory());
        getProduct.setSuppliers(updateProductData.getSuppliers());
        getProduct.setSku(updateProductData.getSku());
        getProduct.setDescription(updateProductData.getDescription());
        getProduct.setPrice(updateProductData.getPrice());
        return productRepo.save(getProduct);
    }

    @Override
    public void deleteProduct(Long id) {
        productRepo.findById(id).orElseThrow(()->new ResourceNotFoundException("Product does not exist"));
        productRepo.deleteById(id);
    }
}
