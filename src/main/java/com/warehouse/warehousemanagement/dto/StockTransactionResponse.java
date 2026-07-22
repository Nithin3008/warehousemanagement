package com.warehouse.warehousemanagement.dto;

import com.warehouse.warehousemanagement.enums.TransactionTypes;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class StockTransactionResponse {

    private Long id;
    private Integer quantity;
    private String note;
    private TransactionTypes transactionTypes;
    private String productName;
    private String warehouseName;
    private Long destinationWarehouseId;
}
