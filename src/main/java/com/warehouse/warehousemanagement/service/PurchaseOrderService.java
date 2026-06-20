package com.warehouse.warehousemanagement.service;

import com.warehouse.warehousemanagement.entity.PurchaseOrder;

import java.util.List;

public interface PurchaseOrderService {
    PurchaseOrder createPurchaseOrder(PurchaseOrder purchaseOrder);

    List<PurchaseOrder> getAllPurchaseOrders();

    PurchaseOrder getPurchaseOrderById(Long id);

    List<PurchaseOrder> getPurchaseOrdersByProduct(Long productId);

    List<PurchaseOrder> getPurchaseOrdersBySupplier(Long supplierId);

    List<PurchaseOrder> getPurchaseOrdersByUser(Long userId);

    PurchaseOrder updatePurchaseOrder(Long id, PurchaseOrder purchaseOrder);

    void deletePurchaseOrder(Long id);
}
