package com.warehouse.warehousemanagement.service;

import com.warehouse.warehousemanagement.dto.StockTransactionRequest;
import com.warehouse.warehousemanagement.dto.StockTransactionResponse;

import java.util.List;

public interface StockTransactionService {
    StockTransactionResponse addTransaction(StockTransactionRequest newTransaction);

    List<StockTransactionResponse> getAllTransaction();

    List<StockTransactionResponse> getTransactionsByProductId(Long productId);

    List<StockTransactionResponse> getTransactionByWarehouseId(Long warehouseId);
}
