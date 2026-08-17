package com.warehouse.warehousemanagement.dto;

import com.warehouse.warehousemanagement.entity.StockTransaction;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.util.List;

@Mapper(componentModel = "spring")
public interface StockTransactionMapper {

    StockTransaction toEntity(StockTransactionRequest request);

    @Mapping(source = "product.name" , target = "productName")
    @Mapping(source = "warehouse.name", target = "warehouseName")
    StockTransactionResponse toResponse (StockTransaction entity);

    @Mapping(source = "prodcut.name" , target = "productName")
    @Mapping(source = "warehouse.name", target = "warehouseName")
    List<StockTransactionResponse> toResponseList(List<StockTransaction> responseList);

    void updateStockTransactionFromRequest(StockTransactionRequest request, @MappingTarget StockTransaction stockTransaction);
}
