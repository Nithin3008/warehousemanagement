package com.warehouse.warehousemanagement.controller;

import com.warehouse.warehousemanagement.dto.StockTransactionRequest;
import com.warehouse.warehousemanagement.dto.StockTransactionResponse;
import com.warehouse.warehousemanagement.entity.StockTransaction;
import com.warehouse.warehousemanagement.service.StockTransactionService;
import jakarta.validation.Valid;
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
    public ResponseEntity<List<StockTransactionResponse>> getAllStockTransaction(){
        List<StockTransactionResponse> getAllTransactions = stockTransactionService.getAllTransaction();
        return ResponseEntity.ok(getAllTransactions);
    }

    @GetMapping("/product/${productId}")
    public ResponseEntity<List<StockTransactionResponse>>getAllTransactionsByProductId(@PathVariable Long productId){
        List<StockTransactionResponse> getProductTransactions = stockTransactionService.getTransactionsByProductId(productId);
        return ResponseEntity.ok(getProductTransactions);
    }

    @GetMapping("/warehouse/${warehouseId}")
    public ResponseEntity<List<StockTransactionResponse>>getAllTransactionsByWarehouseId(@PathVariable Long warehouseId){
        List<StockTransactionResponse> getWarehouseTransactions = stockTransactionService. getTransactionByWarehouseId(warehouseId);
        return ResponseEntity.ok( getWarehouseTransactions);
    }

    @PostMapping
    public ResponseEntity<StockTransactionResponse>createTraansaction(@Valid  @RequestBody StockTransactionRequest newTransaction){
        StockTransactionResponse getNewTransaction = stockTransactionService.addTransaction(newTransaction);
        return ResponseEntity.status(HttpStatus.CREATED).body(getNewTransaction);
    }
}
