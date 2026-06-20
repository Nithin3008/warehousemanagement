package com.warehouse.warehousemanagement.repository;

import com.warehouse.warehousemanagement.entity.Zone;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ZoneRepo extends JpaRepository<Zone,Long> {
    Optional<Zone> findByName(String name);
}
