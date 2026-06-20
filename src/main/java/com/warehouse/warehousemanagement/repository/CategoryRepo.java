package com.warehouse.warehousemanagement.repository;

import com.warehouse.warehousemanagement.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

//JPA breaks down your method name into parts and maps it automatically —
//findByEmail(String email)
//  ↑    ↑
//  │    └── looks for a field called "email" in your Entity
//  └── tells JPA to run a SELECT query
public interface CategoryRepo extends JpaRepository<Category, Long> {
   Optional<Category> findByName(String name);
   boolean existsByName(String name);
}
