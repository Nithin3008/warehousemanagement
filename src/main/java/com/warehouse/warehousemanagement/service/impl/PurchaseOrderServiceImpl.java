package com.warehouse.warehousemanagement.service.impl;

import com.warehouse.warehousemanagement.dto.PurchaseOrderMapper;
import com.warehouse.warehousemanagement.dto.PurchaseOrderRequest;
import com.warehouse.warehousemanagement.dto.PurchaseOrderResponse;
import com.warehouse.warehousemanagement.entity.*;
import com.warehouse.warehousemanagement.enums.PurchaseOrderStatus;
import com.warehouse.warehousemanagement.exception.ResourceNotFoundException;
import com.warehouse.warehousemanagement.repository.ProductRepo;
import com.warehouse.warehousemanagement.repository.PurchaseOrderRepo;
import com.warehouse.warehousemanagement.repository.SupplierRepo;
import com.warehouse.warehousemanagement.repository.WarehouseRepo;
import com.warehouse.warehousemanagement.service.PurchaseOrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PurchaseOrderServiceImpl implements PurchaseOrderService {

    private final PurchaseOrderRepo purchaseOrderRepo;
    private final SupplierRepo supplierRepo;
    private final WarehouseRepo warehouseRepo;
    private final PurchaseOrderMapper purchaseOrderMapper;
    private final ProductRepo productRepo;

    @Override
    public PurchaseOrderResponse createPurchaseOrder(PurchaseOrderRequest newPurchaseOrder) {
        Supplier getSupplier= supplierRepo.findById(newPurchaseOrder.getSupplierId()).orElseThrow(()->new ResourceNotFoundException("Supplier don't exist"));
        Warehouse getWarehouse = warehouseRepo.findById(newPurchaseOrder.getWarehouseId()).orElseThrow(()->new ResourceNotFoundException("warehouse don't exist"));
        Product getProduct =productRepo.findById(newPurchaseOrder.getProductId()).orElseThrow(()->new ResourceNotFoundException("product don't exist"));
        PurchaseOrder newOrder = PurchaseOrder.builder()
               .product(getProduct)
                .supplier(getSupplier)
                .warehouse(getWarehouse)
                .quantity(newPurchaseOrder.getQuantity())
                .build();
        return purchaseOrderMapper.toResponse(purchaseOrderRepo.save(newOrder));
    }

    @Override
    public List<PurchaseOrderResponse> getAllPurchaseOrders() {
        return purchaseOrderMapper.toResponseList(purchaseOrderRepo.findAll());
    }

    @Override
    public PurchaseOrderResponse getPurchaseOrderById(Long id) {
        return purchaseOrderMapper.toResponse(purchaseOrderRepo.findById(id).orElseThrow(()->new ResourceNotFoundException("Cannot find the purchase order with the id provided")));
    }

    @Override
    public List<PurchaseOrderResponse> getPurchaseOrdersByProduct(Long productId) {
        return purchaseOrderMapper.toResponseList(purchaseOrderRepo.findByProductId(productId));
    }

    @Override
    public List<PurchaseOrderResponse> getPurchaseOrdersBySupplier(Long supplierId) {
        return purchaseOrderMapper.toResponseList(purchaseOrderRepo.findBySupplierId(supplierId));
    }

    @Override
    public List<PurchaseOrderResponse> getPurchaseOrdersByUser(Long userId) {
        return purchaseOrderMapper.toResponseList(purchaseOrderRepo.findByUserId(userId));
    }

    @Override
    public PurchaseOrderResponse updatePurchaseOrder(Long id, PurchaseOrderRequest purchaseOrder) {
        PurchaseOrder order= purchaseOrderRepo.findById(id).orElseThrow(()->new ResourceNotFoundException("Cannot find the purchase order"));
        Supplier getSupplier= supplierRepo.findById(purchaseOrder.getSupplierId()).orElseThrow(()->new ResourceNotFoundException("Supplier don't exist"));
        Warehouse getWarehouse = warehouseRepo.findById(purchaseOrder.getWarehouseId()).orElseThrow(()->new ResourceNotFoundException("warehouse don't exist"));
        if(purchaseOrder.getStatus() == PurchaseOrderStatus.Delivered)
            order.setDeliveredAt(LocalDateTime.now());
        order.setQuantity(purchaseOrder.getQuantity());
        order.setSupplier(getSupplier);
        order.setWarehouse(getWarehouse);
        order.setStatus(purchaseOrder.getStatus());

        return purchaseOrderMapper.toResponse(purchaseOrderRepo.save(order)) ;
    }

    @Override
    public void deletePurchaseOrder(Long id) {
        purchaseOrderRepo.deleteById(id);
    }
}
