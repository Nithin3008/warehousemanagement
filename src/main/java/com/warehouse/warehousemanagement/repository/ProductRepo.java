package com.warehouse.warehousemanagement.repository;

import com.warehouse.warehousemanagement.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ProductRepo extends JpaRepository<Product,Long> {
    Optional<Product> findBySku(String sku);
    boolean existsBySku(String name);

    List<Product> findByCategoryId(Long categoryId);
}
