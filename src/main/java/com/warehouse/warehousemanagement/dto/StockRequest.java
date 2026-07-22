package com.warehouse.warehousemanagement.dto;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class StockRequest {

    @NotNull
    private Integer quantity;

    private Long productId;

    private Long zoneId;

    private Long warehouseId;
}
