package com.warehouse.warehousemanagement.controller;

import com.warehouse.warehousemanagement.dto.ProductRequest;
import com.warehouse.warehousemanagement.dto.ProductResponse;
import com.warehouse.warehousemanagement.entity.Product;
import com.warehouse.warehousemanagement.service.impl.ProductServiceImpl;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductServiceImpl productServiceImpl;

    @GetMapping
    public ResponseEntity<List<ProductResponse>>getAllProducts(){
        List<ProductResponse> allProducts = productServiceImpl.getAllProducts();
        return ResponseEntity.ok(allProducts);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductResponse> getProductById(@PathVariable Long id) {
        ProductResponse getProduct = productServiceImpl.getProductById(id);
        return ResponseEntity.ok(getProduct);
    }

    @GetMapping("/category/{categoryId}")
    public ResponseEntity<List<ProductResponse>>getProductByCategoryId(@PathVariable Long categoryId){
        List<ProductResponse> getProductByCategory= productServiceImpl.getProductByCategory(categoryId);
        return ResponseEntity.ok(getProductByCategory);
    }

    @PostMapping
    public ResponseEntity<ProductResponse>createNewProduct(@Valid  @RequestBody ProductRequest newProduct){
        ProductResponse getNewProduct =productServiceImpl.createProduct(newProduct);
        return ResponseEntity.status(HttpStatus.CREATED).body(getNewProduct);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProductResponse>updateProduct(@PathVariable  Long id,@Valid @RequestBody ProductRequest newProduct) {
        ProductResponse updatedProduct = productServiceImpl.updateProduct(id, newProduct);
        return ResponseEntity.ok(updatedProduct);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProduct(@PathVariable Long id) {
        productServiceImpl.deleteProduct(id);
        return ResponseEntity.noContent().build();
    }
}
