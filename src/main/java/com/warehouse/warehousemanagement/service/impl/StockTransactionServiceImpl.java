package com.warehouse.warehousemanagement.service.impl;

import com.warehouse.warehousemanagement.entity.Product;
import com.warehouse.warehousemanagement.entity.Stock;
import com.warehouse.warehousemanagement.entity.StockTransaction;
import com.warehouse.warehousemanagement.entity.Warehouse;
import com.warehouse.warehousemanagement.enums.TransactionTypes;
import com.warehouse.warehousemanagement.exception.InvalidOperationException;
import com.warehouse.warehousemanagement.exception.ResourceNotFoundException;
import com.warehouse.warehousemanagement.repository.ProductRepo;
import com.warehouse.warehousemanagement.repository.StockRepo;
import com.warehouse.warehousemanagement.repository.StockTransactionRepo;
import com.warehouse.warehousemanagement.repository.WarehouseRepo;
import com.warehouse.warehousemanagement.service.StockTransactionService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StockTransactionServiceImpl implements StockTransactionService {

    private final ProductRepo productRepo;
    private final WarehouseRepo warehouseRepo;
    private final StockTransactionRepo stockTransactionRepo;
    private final StockRepo stockRepo;

    @Override
    @Transactional
    public StockTransaction addTransaction(StockTransaction newTransaction) {
        Long productId = newTransaction.getProduct().getId();
        Long warehouseId = newTransaction.getWarehouse().getId();
        Long destinationWarehouseId = newTransaction.getDestinationWarehouseId();
        Product getProducts = productRepo.findById(productId).orElseThrow(() -> new ResourceNotFoundException("Product not found"));
        Warehouse getWarehouse = warehouseRepo.findById(warehouseId).orElseThrow(() -> new ResourceNotFoundException("Warehouse not found"));
        Stock getStock = stockRepo.findByProductIdAndWarehouseId(productId, warehouseId);


        if (newTransaction.getTransactionType() == TransactionTypes.In) {
            if (getStock == null) {
                getStock = Stock.builder()
                        .product(getProducts)
                         .warehouse(getWarehouse)
                        .quantity(0)
                        .build();
            }
            getStock.setQuantity(getStock.getQuantity() + newTransaction.getQuantity());
            stockRepo.save(getStock);
        } else if (newTransaction.getTransactionType() == TransactionTypes.Out) {
            if (getStock.getQuantity() >= newTransaction.getQuantity()) {
                getStock.setQuantity(getStock.getQuantity() - newTransaction.getQuantity());
                stockRepo.save(getStock);
            } else throw new InvalidOperationException("Stock Quantity is less");
        } else if (newTransaction.getTransactionType() == TransactionTypes.Transfer) {
            warehouseRepo.findById(destinationWarehouseId).orElseThrow(() -> new ResourceNotFoundException("Destination Warehoue not found"));
            if (getStock.getQuantity() >= newTransaction.getQuantity()) {
                getStock.setQuantity(getStock.getQuantity() - newTransaction.getQuantity());
                stockRepo.save(getStock);
                Stock getStockFromWarehouse = stockRepo.findByProductIdAndWarehouseId(productId, destinationWarehouseId);
                getStockFromWarehouse.setQuantity(getStockFromWarehouse.getQuantity() + newTransaction.getQuantity());
                stockRepo.save(getStockFromWarehouse);
            } else throw new InvalidOperationException("Stock Quantity is less");
        } else throw new InvalidOperationException("Stock Quantity is less");
        stockTransactionRepo.save(newTransaction);
        return newTransaction;
    }

    @Override
    public List<StockTransaction> getAllTransaction() {
        return stockTransactionRepo.findAll();
    }

    @Override
    public List<StockTransaction> getTransactionsByProductId(Long productId) {
        return stockTransactionRepo.findByProductId(productId);
    }

    @Override
    public List<StockTransaction> getTransactionByWarehouseId(Long warehouseId) {
        return stockTransactionRepo.findByWarehouseId(warehouseId);
    }
}
