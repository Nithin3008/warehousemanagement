package com.warehouse.warehousemanagement.controller;

import com.warehouse.warehousemanagement.dto.PurchaseOrderRequest;
import com.warehouse.warehousemanagement.dto.PurchaseOrderResponse;
import com.warehouse.warehousemanagement.entity.PurchaseOrder;
import com.warehouse.warehousemanagement.service.PurchaseOrderService;
import com.warehouse.warehousemanagement.service.impl.PurchaseOrderServiceImpl;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/purchaseorder")
@RequiredArgsConstructor
public class PurchaseOrderController {

    private final PurchaseOrderServiceImpl purchaseOrderServiceImpl;

    @GetMapping
    public ResponseEntity<List<PurchaseOrderResponse>>getAllPurchaseOrders(){
        List<PurchaseOrderResponse>orders=purchaseOrderServiceImpl.getAllPurchaseOrders();
        return ResponseEntity.ok(orders);
    }

    @GetMapping("/{id}")
    public ResponseEntity<PurchaseOrderResponse> getPurchaseOrder(@PathVariable Long id){
        PurchaseOrderResponse order = purchaseOrderServiceImpl.getPurchaseOrderById(id);
        return ResponseEntity.ok(order);
    }

    @GetMapping("/product/{productId}")
    public ResponseEntity<List<PurchaseOrderResponse>>getPurchaseOrderByProductId(@PathVariable Long productId){
        List<PurchaseOrderResponse> productOrders = purchaseOrderServiceImpl.getPurchaseOrdersByProduct(productId);
        return ResponseEntity.ok(productOrders);
    }

    @GetMapping("/supplier/{supplierId}")
    public ResponseEntity<List<PurchaseOrderResponse>>getPurchaseOrderBySupplierId(@PathVariable Long supplierId){
        List<PurchaseOrderResponse>supplierOrders = purchaseOrderServiceImpl.getPurchaseOrdersBySupplier(supplierId);
        return ResponseEntity.ok(supplierOrders);
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<PurchaseOrderResponse>>getPurchaseOrderByUserId(@PathVariable Long userId){
        List<PurchaseOrderResponse>userOrders = purchaseOrderServiceImpl.getPurchaseOrdersByUser(userId);
        return ResponseEntity.ok(userOrders);
    }

    @PostMapping
    public ResponseEntity<PurchaseOrderResponse>createNewPurchaseOrder(@Valid  @RequestBody PurchaseOrderRequest newOrder){
        PurchaseOrderResponse order = purchaseOrderServiceImpl.createPurchaseOrder(newOrder);
        return ResponseEntity.status(HttpStatus.CREATED).body(order);
    }

    @PutMapping("/{id}")
    public ResponseEntity<PurchaseOrderResponse>updatePurchaseOrder(@Valid @RequestBody PurchaseOrderRequest updatePurchaseOrder, @PathVariable Long id){
        PurchaseOrderResponse updateOrder = purchaseOrderServiceImpl.updatePurchaseOrder(id,updatePurchaseOrder);
        return ResponseEntity.ok(updateOrder);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePurchaseOrder(@PathVariable Long id){
        purchaseOrderServiceImpl.deletePurchaseOrder(id);
        return ResponseEntity.noContent().build();
    }
}
