package com.warehouse.warehousemanagement.controller;

import com.warehouse.warehousemanagement.entity.Product;
import com.warehouse.warehousemanagement.service.impl.ProductServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductServiceImpl productServiceImpl;

    @GetMapping
    public ResponseEntity<List<Product>>getAllProducts(){
        List<Product> allProducts = productServiceImpl.getAllProducts();
        return ResponseEntity.ok(allProducts);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Product> getProductById(@PathVariable Long id) {
        Product getProduct = productServiceImpl.getProductById(id);
        return ResponseEntity.ok(getProduct);
    }

    @GetMapping("/category/{categoryId}")
    public ResponseEntity<List<Product>>getProductByCategoryId(@PathVariable Long categoryId){
        List<Product> getProductByCategory= productServiceImpl.getProductByCategory(categoryId);
        return ResponseEntity.ok(getProductByCategory);
    }

    @PostMapping
    public ResponseEntity<Product>createNewProduct(@RequestBody Product newProduct){
        Product getNewProduct =productServiceImpl.createProduct(newProduct);
        return ResponseEntity.status(HttpStatus.CREATED).body(getNewProduct);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Product>updateProduct(@PathVariable  Long id, @RequestBody Product newProduct) {
        Product updatedProduct = productServiceImpl.updateProduct(id, newProduct);
        return ResponseEntity.ok(updatedProduct);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProduct(@PathVariable Long id) {
        productServiceImpl.deleteProduct(id);
        return ResponseEntity.noContent().build();
    }
}
