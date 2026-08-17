package com.warehouse.warehousemanagement.controller;

import com.warehouse.warehousemanagement.dto.StockRequest;
import com.warehouse.warehousemanagement.dto.StockResponse;
import com.warehouse.warehousemanagement.entity.Stock;
import com.warehouse.warehousemanagement.service.impl.StockServiceImpl;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/stocks")
@RequiredArgsConstructor
public class StockController {
    private final StockServiceImpl stockService;

    @GetMapping
    public ResponseEntity<List<StockResponse>>getAllStock(){
        List<StockResponse> stocks=stockService.getAllStocks();
        return ResponseEntity.ok(stocks);
    }

    @GetMapping("/{id}")
    public ResponseEntity<StockResponse>getStockById(@PathVariable Long id){
        StockResponse getStock=stockService.getStockById(id);
        return ResponseEntity.ok(getStock);
    }

    @GetMapping("/product/{productId}")
    public ResponseEntity<List<StockResponse>>getStockByProductId(@PathVariable Long producId){
        List<StockResponse>productStocks= stockService.getStockByProductId(producId);
        return ResponseEntity.ok(productStocks);
    }

    @GetMapping("/warehouse/{warehouseId}")
    public ResponseEntity<List<StockResponse>> getStockWarehouseId(@PathVariable Long warehouseId){
        List<StockResponse>warehouseStocks= stockService.getStockByProductId(warehouseId);
        return ResponseEntity.ok(warehouseStocks);
    }

    @PostMapping
    public ResponseEntity<StockResponse> createStock(@Valid  @RequestBody StockRequest newStock) {
        StockResponse createdStock = stockService.createNewStock(newStock);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(createdStock);
    }

    @PutMapping("/{id}")
    public ResponseEntity<StockResponse>updateExistingStock(@PathVariable Long id, @Valid @RequestBody StockRequest updateStock){
        StockResponse updatedStock = stockService.updateStock(id,updateStock);
        return ResponseEntity.ok(updatedStock);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void>deleteStock(@PathVariable Long id){
        stockService.deleteStock(id);
        return ResponseEntity.noContent().build();
    }

}
