package com.warehouse.warehousemanagement.service.impl;

import com.warehouse.warehousemanagement.dto.ProductMapper;
import com.warehouse.warehousemanagement.dto.ProductRequest;
import com.warehouse.warehousemanagement.dto.ProductResponse;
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
    private final ProductMapper productMapper;

    @Override
    public List<ProductResponse> getAllProducts() {
        return productMapper.toResponseList(productRepo.findAll());
    }

    @Override
    public ProductResponse getProductById(Long id) {
        return productMapper.toResponse(productRepo.findById(id).orElseThrow(()->new ResourceNotFoundException("Product not found")));
    }

    @Override
    public ProductResponse createProduct( ProductRequest newProduct) {
        if(productRepo.existsBySku(newProduct.getSku()))
            throw new DuplicateResourceException("Sku exists");
        Category category = categoryRepo.findById(newProduct.getCategoryId()).orElseThrow(()->new ResourceNotFoundException("Category Does not exist"));
        Supplier supplier =supplierRepo.findById(newProduct.getSupplierId()).orElseThrow(()->new ResourceNotFoundException("Supplier Does not exist"));
        Product newProductCreated = Product.builder()
                .name(newProduct.getName())
                .sku(newProduct.getSku())
                .description(newProduct.getDescription())
                .price(newProduct.getPrice())
                .quantity(newProduct.getQuantity())
                .minimumStockThreshold(newProduct.getMinimumStockThreshold())
                .category(category)
                .suppliers(supplier)
                .build();
        return productMapper.toResponse( productRepo.save(newProductCreated));
    }

    @Override
    public List<ProductResponse> getProductByCategory(Long categoryId) {
        categoryRepo.findById(categoryId).orElseThrow(()->new ResourceNotFoundException("Category not found"));
        return productMapper.toResponseList( productRepo.findByCategoryId(categoryId));
    }

    @Override
    public ProductResponse updateProduct(Long id,  ProductRequest updateProductData) {
        Product getProduct =productRepo.findById(id).orElseThrow(()->new ResourceNotFoundException("Product not found"));
        Category getCategory = categoryRepo.findById(updateProductData.getCategoryId()).orElseThrow(()->new ResourceNotFoundException("Category Does not exist"));
        Supplier getSupplier = supplierRepo.findById(updateProductData.getSupplierId()).orElseThrow(()->new ResourceNotFoundException("Supplier Does not exist"));
        getProduct.setName(updateProductData.getName());
        getProduct.setCategory(getCategory);
        getProduct.setSuppliers(getSupplier);
        getProduct.setSku(updateProductData.getSku());
        getProduct.setDescription(updateProductData.getDescription());
        getProduct.setPrice(updateProductData.getPrice());
        return productMapper.toResponse(productRepo.save(getProduct));
    }

    @Override
    public void deleteProduct(Long id) {
        productRepo.findById(id).orElseThrow(()->new ResourceNotFoundException("Product does not exist"));
        productRepo.deleteById(id);
    }
}
