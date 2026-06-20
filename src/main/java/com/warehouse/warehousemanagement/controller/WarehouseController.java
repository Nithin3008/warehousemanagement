package com.warehouse.warehousemanagement.controller;

import com.warehouse.warehousemanagement.entity.Warehouse;
import com.warehouse.warehousemanagement.service.WarehouseService;
import com.warehouse.warehousemanagement.service.impl.WarehouseServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/warehouse")
public class WarehouseController {

    private final WarehouseServiceImpl warehouseServiceImpl;

    @GetMapping
    public ResponseEntity<List<Warehouse>> getAllWarehouses(){
        List<Warehouse>allWarehouses = warehouseServiceImpl.getWarehouses();
        return ResponseEntity.ok(allWarehouses);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Warehouse> getWarehouseById(@PathVariable Long id){
        Warehouse getWarehouse =warehouseServiceImpl.getWarehouseById(id);
        return ResponseEntity.ok(getWarehouse);
    }

    @PostMapping
    public ResponseEntity<Warehouse> createNewWarehouse(@RequestBody Warehouse newWarehouse){
        Warehouse newWarehouseCreate = warehouseServiceImpl.createWarehouse(newWarehouse);
        return ResponseEntity.status(HttpStatus.CREATED).body(newWarehouseCreate);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Warehouse> updateWarehouse(@PathVariable Long id, @RequestBody Warehouse warehouse){
        Warehouse updatedWarehouse= warehouseServiceImpl.updateWarehouse(id, warehouse);
        return ResponseEntity.ok(updatedWarehouse);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void>deleteWarehouse(@PathVariable Long id){
        warehouseServiceImpl.deleteWarehouse(id);
        return ResponseEntity.noContent().build();
    }
}
