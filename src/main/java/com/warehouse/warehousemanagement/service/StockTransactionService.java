package com.warehouse.warehousemanagement.service;

import com.warehouse.warehousemanagement.entity.StockTransaction;

import java.util.List;

public interface StockTransactionService {
    StockTransaction addTransaction(StockTransaction newTransaction);

    List<StockTransaction> getAllTransaction();

    List<StockTransaction> getTransactionsByProductId(Long productId);

    List<StockTransaction> getTransactionByWarehouseId(Long warehouseId);
}
