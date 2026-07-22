package com.warehouse.warehousemanagement.dto;

import com.warehouse.warehousemanagement.enums.TransactionTypes;
import jakarta.validation.constraints.Min;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class StockTransactionRequest {

    @Min(0)
    private Integer quantity;

    private String note;

    private TransactionTypes transactionType;

    private Long productId;

    private Long warehouseId;

    private Long destinationWarehouseId;
}
