package com.warehouse.warehousemanagement.service.impl;

import com.warehouse.warehousemanagement.dto.StockMapper;
import com.warehouse.warehousemanagement.dto.StockRequest;
import com.warehouse.warehousemanagement.dto.StockResponse;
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
    private final StockMapper stockMapper;

    @Override
    public StockResponse createNewStock( StockRequest newStock) {
        boolean check =stockRepo.existsByProductIdAndWarehouseIdAndZoneId(newStock.getProductId(), newStock.getWarehouseId(),newStock.getZoneId());
        if(check)
            throw new DuplicateResourceException("Stock Exists");
        Stock newlyCreatedStock = stockMapper.toEntity(newStock);
        return stockMapper.toResponse(stockRepo.save(newlyCreatedStock)) ;
    }

    @Override
    public List<StockResponse> getAllStocks() {
        return stockMapper.toResponseList(stockRepo.findAll());
    }

    @Override
    public StockResponse getStockById(Long id) {
        return stockMapper.toResponse(stockRepo.findById(id).orElseThrow(()->  new ResourceNotFoundException("Stock not found")));
    }

    @Override
    public List<StockResponse> getStockByProductId(Long productId) {
            List<Stock> productStock = stockRepo.findByProductId(productId);
            if(productStock.isEmpty())
                throw new ResourceNotFoundException("Porduct out of stock");
            return stockMapper.toResponseList(productStock);
    }

    @Override
    public List<StockResponse> getStockByWarehouseId(Long warehouseId) {
        List<Stock> warehouseStock = stockRepo.findByWarehouseId(warehouseId);
        if(warehouseStock.isEmpty())
            throw new ResourceNotFoundException("Porduct out of stock");
        return stockMapper.toResponseList(warehouseStock);
    }

    @Override
    public StockResponse updateStock(Long id, StockRequest updateStock) {
        Stock findStock = stockRepo.findById(id).orElseThrow(()->new ResourceNotFoundException("Stock doens't exist"));
        if(updateStock.getQuantity()<0)
            throw new InvalidOperationException("Negative quantity");
        findStock.setQuantity(updateStock.getQuantity());
        return stockMapper.toResponse(stockRepo.save(findStock));
    }

    @Override
    public void deleteStock(Long id) {
        stockRepo.findById(id).orElseThrow(()->new ResourceNotFoundException("Stock doens't exist"));
        stockRepo.deleteById(id);
    }
}
