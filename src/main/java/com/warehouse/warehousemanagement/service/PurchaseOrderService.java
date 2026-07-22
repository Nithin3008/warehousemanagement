package com.warehouse.warehousemanagement.service;

import com.warehouse.warehousemanagement.dto.PurchaseOrderRequest;
import com.warehouse.warehousemanagement.dto.PurchaseOrderResponse;

import java.util.List;

public interface PurchaseOrderService {
    PurchaseOrderResponse createPurchaseOrder(PurchaseOrderRequest purchaseOrder);

    List<PurchaseOrderResponse> getAllPurchaseOrders();

    PurchaseOrderResponse getPurchaseOrderById(Long id);

    List<PurchaseOrderResponse> getPurchaseOrdersByProduct(Long productId);

    List<PurchaseOrderResponse> getPurchaseOrdersBySupplier(Long supplierId);

    List<PurchaseOrderResponse> getPurchaseOrdersByUser(Long userId);

    PurchaseOrderResponse updatePurchaseOrder(Long id, PurchaseOrderRequest purchaseOrder);

    void deletePurchaseOrder(Long id);
}
