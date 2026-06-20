package com.warehouse.warehousemanagement.service.impl;

import com.warehouse.warehousemanagement.exception.ResourceNotFoundException;
import com.warehouse.warehousemanagement.repository.PurchaseOrderRepo;
import com.warehouse.warehousemanagement.entity.PurchaseOrder;
import com.warehouse.warehousemanagement.service.PurchaseOrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class PurchaseOrderServiceImpl implements PurchaseOrderService {

    private final PurchaseOrderRepo purchaseOrderRepo;
    @Override
    public PurchaseOrder createPurchaseOrder(PurchaseOrder newPurchaseOrder) {
        com.warehouse.warehousemanagement.entity.PurchaseOrder a = purchaseOrderRepo.save(newPurchaseOrder);
        return a;
    }

    @Override
    public List<PurchaseOrder> getAllPurchaseOrders() {
        return purchaseOrderRepo.findAll();
    }

    @Override
    public PurchaseOrder getPurchaseOrderById(Long id) {
        return purchaseOrderRepo.findById(id).orElseThrow(()->new ResourceNotFoundException("Cannot find the purchase order with the id provided"));
    }

    @Override
    public List<PurchaseOrder> getPurchaseOrdersByProduct(Long productId) {
        return purchaseOrderRepo.findByProductId(productId);
    }

    @Override
    public List<PurchaseOrder> getPurchaseOrdersBySupplier(Long supplierId) {
        return purchaseOrderRepo.findBySupplierId(supplierId);
    }

    @Override
    public List<PurchaseOrder> getPurchaseOrdersByUser(Long userId) {
        return purchaseOrderRepo.findByUserId(userId);
    }

    @Override
    public PurchaseOrder updatePurchaseOrder(Long id, PurchaseOrder purchaseOrder) {
        PurchaseOrder order= purchaseOrderRepo.findById(id).orElseThrow(()->new ResourceNotFoundException("Cannot find the purchase order"));
        order.setQuantity(purchaseOrder.getQuantity());
        order.setDeliveredAt(purchaseOrder.getDeliveredAt());
        order.setSupplier(purchaseOrder.getSupplier());
        order.setWarehouse(purchaseOrder.getWarehouse());
        order.setStatus(purchaseOrder.getStatus());
        purchaseOrderRepo.save(order);
        return order;
    }

    @Override
    public void deletePurchaseOrder(Long id) {
        purchaseOrderRepo.deleteById(id);
    }
}
