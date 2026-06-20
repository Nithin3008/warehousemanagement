package com.warehouse.warehousemanagement.repository;

import com.warehouse.warehousemanagement.entity.Product;
import com.warehouse.warehousemanagement.entity.Stock;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface StockRepo extends JpaRepository<Stock,Long> {
   List<Stock>findByProductId(Long id);

   List<Stock>findByWarehouseId(Long Id);

    Stock findByProductIdAndWarehouseId(Long productId, Long warehouseId);

    boolean existsByProductIdAndWarehouseIdAndZoneId(
            Long productId,
            Long warehouseId,
            Long zoneId
    );
}
//existsByProductIdAndWarehouseIdAndZoneId(
//        Long productId,
//        Long warehouseId,
//        Long zoneId
//)
//existsBy → run EXISTS query
//Product  → look at product field
//Id       → get id of that product object
//And      → combine condition
//Warehouse → look at warehouse field
//Id        → get id of that warehouse object
//And       → combine condition
//Zone      → look at zone field
//Id        → get id of that zone object

//below is the query it will perform
//
//SELECT EXISTS (
//        SELECT 1 FROM stock
//                WHERE product_id = ?
//                AND warehouse_id = ?
//                AND zone_id = ?
//)

//When your entity has object relationships — JPA lets you drill into them using FieldNameId pattern — no need to check separately!