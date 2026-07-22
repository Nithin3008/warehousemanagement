package com.warehouse.warehousemanagement.dto;

import com.warehouse.warehousemanagement.enums.PurchaseOrderStatus;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PurchaseOrderRequest {

    @NotNull
    private Integer quantity;

    @NotNull
    private PurchaseOrderStatus status;

    private Long supplierId;

    private Long productId;

    private Long userId;

    private Long warehouseId;
}
