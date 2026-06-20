package com.warehouse.warehousemanagement.repository;

import com.warehouse.warehousemanagement.entity.Supplier;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface SupplierRepo extends JpaRepository<Supplier,Long> {
    Optional<Supplier> findByEmail(String email);
    boolean existsByEmail(String email);
}
