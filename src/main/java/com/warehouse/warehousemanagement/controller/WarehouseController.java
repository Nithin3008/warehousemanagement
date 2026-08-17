package com.warehouse.warehousemanagement.controller;

import com.warehouse.warehousemanagement.dto.WarehouseRequest;
import com.warehouse.warehousemanagement.dto.WarehouseResponse;
import com.warehouse.warehousemanagement.entity.Warehouse;
import com.warehouse.warehousemanagement.service.WarehouseService;
import com.warehouse.warehousemanagement.service.impl.WarehouseServiceImpl;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/warehouse")
public class WarehouseController {

    private final WarehouseServiceImpl warehouseServiceImpl;

    @GetMapping
    public ResponseEntity<List<WarehouseResponse>> getAllWarehouses(){
        List<WarehouseResponse>allWarehouses = warehouseServiceImpl.getWarehouses();
        return ResponseEntity.ok(allWarehouses);
    }

    @GetMapping("/{id}")
    public ResponseEntity<WarehouseResponse> getWarehouseById(@PathVariable Long id){
        WarehouseResponse getWarehouse =warehouseServiceImpl.getWarehouseById(id);
        return ResponseEntity.ok(getWarehouse);
    }

    @PostMapping
    public ResponseEntity<WarehouseResponse> createNewWarehouse(@Valid @RequestBody WarehouseRequest newWarehouse){
        WarehouseResponse newWarehouseCreate = warehouseServiceImpl.createWarehouse(newWarehouse);
        return ResponseEntity.status(HttpStatus.CREATED).body(newWarehouseCreate);
    }

    @PutMapping("/{id}")
    public ResponseEntity<WarehouseResponse> updateWarehouse(@PathVariable Long id, @Valid @RequestBody WarehouseRequest warehouse){
        WarehouseResponse updatedWarehouse= warehouseServiceImpl.updateWarehouse(id, warehouse);
        return ResponseEntity.ok(updatedWarehouse);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void>deleteWarehouse(@PathVariable Long id){
        warehouseServiceImpl.deleteWarehouse(id);
        return ResponseEntity.noContent().build();
    }
}
