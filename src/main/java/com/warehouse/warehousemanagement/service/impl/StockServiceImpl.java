package com.warehouse.warehousemanagement.service.impl;

import com.warehouse.warehousemanagement.entity.Product;
import com.warehouse.warehousemanagement.entity.Stock;
import com.warehouse.warehousemanagement.exception.DuplicateResourceException;
import com.warehouse.warehousemanagement.exception.InvalidOperationException;
import com.warehouse.warehousemanagement.exception.ResourceNotFoundException;
import com.warehouse.warehousemanagement.repository.ProductRepo;
import com.warehouse.warehousemanagement.repository.StockRepo;
import com.warehouse.warehousemanagement.repository.WarehouseRepo;
import com.warehouse.warehousemanagement.repository.ZoneRepo;
import com.warehouse.warehousemanagement.service.StockService;
import lombok.Builder;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Builder
public class StockServiceImpl implements StockService {
    private final StockRepo stockRepo;
    private final ProductRepo productRepo;
    private final WarehouseRepo warehouseRepo;
    private final ZoneRepo zoneRepo;

    @Override
    public Stock createNewStock(Stock newStock) {
        boolean check =stockRepo.existsByProductIdAndWarehouseIdAndZoneId(newStock.getProduct().getId(), newStock.getWarehouse().getId(),newStock.getZone().getId());
        if(check)
            throw new DuplicateResourceException("Stock Exists");
        return stockRepo.save(newStock);
    }

    @Override
    public List<Stock> getAllStocks() {
        return stockRepo.findAll();
    }

    @Override
    public Stock getStockById(Long id) {
        return stockRepo.findById(id).orElseThrow(()->  new ResourceNotFoundException("Stock not found"));
    }

    @Override
    public List<Stock> getStockByProductId(Long productId) {
            List<Stock> productStock = stockRepo.findByProductId(productId);
            if(productStock.isEmpty())
                throw new ResourceNotFoundException("Porduct out of stock");
            return productStock;
    }

    @Override
    public List<Stock> getStockByWarehouseId(Long warehouseId) {
        List<Stock> warehouseStock = stockRepo.findByWarehouseId(warehouseId);
        if(warehouseStock.isEmpty())
            throw new ResourceNotFoundException("Porduct out of stock");
        return warehouseStock;
    }

    @Override
    public Stock updateStock(Long id, Stock updateStock) {
        Stock findStock = stockRepo.findById(id).orElseThrow(()->new ResourceNotFoundException("Stock doens't exist"));
        if(updateStock.getQuantity()<0)
            throw new InvalidOperationException("Negative quantity");
        findStock.setQuantity(updateStock.getQuantity());
        return stockRepo.save(findStock);
    }

    @Override
    public void deleteStock(Long id) {
        stockRepo.findById(id).orElseThrow(()->new ResourceNotFoundException("Stock doens't exist"));
        stockRepo.deleteById(id);
    }
}
