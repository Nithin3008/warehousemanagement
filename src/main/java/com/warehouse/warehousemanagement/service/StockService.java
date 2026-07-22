package com.warehouse.warehousemanagement.service;

import com.warehouse.warehousemanagement.dto.StockRequest;
import com.warehouse.warehousemanagement.dto.StockResponse;

import java.util.List;

public interface StockService {

    StockResponse createNewStock(StockRequest newStock);

    List<StockResponse> getAllStocks();

    StockResponse getStockById(Long id);

    List<StockResponse> getStockByProductId(Long productId);

    List<StockResponse>getStockByWarehouseId(Long warehouseId);

    StockResponse updateStock(Long id, StockRequest updateStock);

    void deleteStock(Long id);
}
