package com.warehouse.warehousemanagement.controller;

import com.warehouse.warehousemanagement.entity.StockTransaction;
import com.warehouse.warehousemanagement.service.StockTransactionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/stocktransaction")
@RequiredArgsConstructor
public class StockTransactionController {

    private final StockTransactionService stockTransactionService;

    @GetMapping
    public ResponseEntity<List<StockTransaction>> getAllStockTransaction(){
        List<StockTransaction> getAllTransactions = stockTransactionService.getAllTransaction();
        return ResponseEntity.ok(getAllTransactions);
    }

    @GetMapping("/product/${productId}")
    public ResponseEntity<List<StockTransaction>>getAllTransactionsByProductId(@PathVariable Long productId){
        List<StockTransaction> getProductTransactions = stockTransactionService.getTransactionsByProductId(productId);
        return ResponseEntity.ok(getProductTransactions);
    }

    @GetMapping("/warehouse/${warehouseId}")
    public ResponseEntity<List<StockTransaction>>getAllTransactionsByWarehouseId(@PathVariable Long warehouseId){
        List<StockTransaction> getWarehouseTransactions = stockTransactionService. getTransactionByWarehouseId(warehouseId);
        return ResponseEntity.ok( getWarehouseTransactions);
    }

    @PostMapping
    public ResponseEntity<StockTransaction>createTraansaction(@RequestBody StockTransaction newTransaction){
        StockTransaction getNewTransaction = stockTransactionService.addTransaction(newTransaction);
        return ResponseEntity.status(HttpStatus.CREATED).body(getNewTransaction);
    }
}
