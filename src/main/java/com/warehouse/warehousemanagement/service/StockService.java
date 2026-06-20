package com.warehouse.warehousemanagement.service;

import com.warehouse.warehousemanagement.entity.Stock;

import java.util.List;

public interface StockService {

    Stock createNewStock(Stock newStock);

    List<Stock> getAllStocks();

    Stock getStockById(Long id);

    List<Stock> getStockByProductId(Long productId);

    List<Stock>getStockByWarehouseId(Long warehouseId);

    Stock updateStock(Long id, Stock updateStock);

    void deleteStock(Long id);
}
