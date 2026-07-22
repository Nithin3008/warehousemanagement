package com.warehouse.warehousemanagement.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class StockResponse {

    private Integer quantity;

    private String zoneName;

    private String warehouseName;

    private String productName;
}
