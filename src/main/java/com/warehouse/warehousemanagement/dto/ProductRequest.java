package com.warehouse.warehousemanagement.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductRequest {

    @NotNull
    private String name;

    private String sku;

    private String description;

    private Double price;

    @Min(0)
    private Integer quantity;

    @Min(0)
    private Integer minimumStockThreshold;

    @NotNull
    private Long categoryId;

    @NotNull
    private Long supplierId;
}
