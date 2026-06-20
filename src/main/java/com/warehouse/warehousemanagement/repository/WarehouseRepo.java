package com.warehouse.warehousemanagement.repository;

import com.warehouse.warehousemanagement.entity.Warehouse;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface WarehouseRepo extends JpaRepository<Warehouse,Long> {
    Optional<Warehouse> findByCity(String city);
}
