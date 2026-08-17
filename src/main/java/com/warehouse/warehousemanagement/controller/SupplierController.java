package com.warehouse.warehousemanagement.controller;

import com.warehouse.warehousemanagement.dto.SupplierRequest;
import com.warehouse.warehousemanagement.dto.SupplierResponse;
import com.warehouse.warehousemanagement.entity.Supplier;
import com.warehouse.warehousemanagement.service.SupplierService;
import com.warehouse.warehousemanagement.service.impl.SupplierServiceImpl;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/supplier")
@RequiredArgsConstructor
public class SupplierController {

    private final SupplierServiceImpl supplierService;

    @PostMapping
    public ResponseEntity<SupplierResponse> createSupplier(@Valid  @RequestBody SupplierRequest newSupplier) {
        SupplierResponse newCreatedSuppler = supplierService.createSupplier(newSupplier);
        return ResponseEntity.status(HttpStatus.CREATED).body(newCreatedSuppler);
    }

    @GetMapping("/{id}")
    public ResponseEntity<SupplierResponse> getSupplierById(@PathVariable Long id) {
        SupplierResponse getSupplier = supplierService.getSupplierById(id);
        return ResponseEntity.ok(getSupplier);
    }

//    For put we need to send all the details even there is no change, For patch we can send only the updated details
    @PutMapping("/{id}")
    public ResponseEntity<SupplierResponse>updateSupplier(@PathVariable Long id, @Valid @RequestBody SupplierRequest updateSupplerData) {
        SupplierResponse updateSupplier = supplierService.updateSupplier(id,updateSupplerData);
        return  ResponseEntity.ok(updateSupplier);
    }

    @GetMapping
    public ResponseEntity<List<SupplierResponse>>getAllSupplier() {
        List<SupplierResponse> allSuppliers = supplierService.getSupplier();
        return ResponseEntity.ok(allSuppliers);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSupplier(@PathVariable Long id) {
        supplierService. deleteSupplier(id);
        return ResponseEntity.noContent().build();
    }

}
