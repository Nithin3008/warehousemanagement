package com.warehouse.warehousemanagement.service.impl;

import com.warehouse.warehousemanagement.dto.StockTransactionMapper;
import com.warehouse.warehousemanagement.dto.StockTransactionRequest;
import com.warehouse.warehousemanagement.dto.StockTransactionResponse;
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
    private final StockTransactionMapper stockTransactionMapper;

    @Override
    @Transactional
    public StockTransactionResponse addTransaction(StockTransactionRequest newTransaction) {
        Long productId = newTransaction.getProductId();
        Long warehouseId = newTransaction.getWarehouseId();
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
        StockTransaction createNewTransaction = stockTransactionMapper.toEntity(newTransaction);

        return stockTransactionMapper.toResponse(stockTransactionRepo.save( createNewTransaction));
    }

    @Override
    public List<StockTransactionResponse> getAllTransaction() {
        return stockTransactionMapper.toResponseList(stockTransactionRepo.findAll());
    }

    @Override
    public List<StockTransactionResponse> getTransactionsByProductId(Long productId) {
        return stockTransactionMapper.toResponseList(stockTransactionRepo.findByProductId(productId));
    }

    @Override
    public List<StockTransactionResponse> getTransactionByWarehouseId(Long warehouseId) {
        return stockTransactionMapper.toResponseList(stockTransactionRepo.findByWarehouseId(warehouseId));
    }
}
