package com.warehouse.warehousemanagement.repository;

import com.warehouse.warehousemanagement.entity.PurchaseOrder;
import com.warehouse.warehousemanagement.enums.PurchaseOrderStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface PurchaseOrderRepo extends JpaRepository<PurchaseOrder,Long> {
    List<PurchaseOrder> findByStatus( PurchaseOrderStatus status);
    List<PurchaseOrder> findByProductId(Long productId);
    List<PurchaseOrder> findBySupplierId(Long supplierId);
    List<PurchaseOrder> findByUserId(Long userId);
}
