package com.warehouse.warehousemanagement.repository;

import com.warehouse.warehousemanagement.entity.Stock;
import com.warehouse.warehousemanagement.entity.StockTransaction;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface StockTransactionRepo extends JpaRepository<StockTransaction,Long> {
    List<StockTransaction> findByProductId(Long id);

    List<StockTransaction> findByWarehouseId(Long id);


}
