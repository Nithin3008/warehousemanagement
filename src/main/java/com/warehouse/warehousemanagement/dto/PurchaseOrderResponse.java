package com.warehouse.warehousemanagement.dto;

import com.warehouse.warehousemanagement.enums.PurchaseOrderStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PurchaseOrderResponse {

    private Integer quantity;

    private PurchaseOrderStatus status;

    private String supplierName;

    private String productName;

    private String userName;

    private String warehouseName;

    private LocalDateTime deliveredAt;
}
