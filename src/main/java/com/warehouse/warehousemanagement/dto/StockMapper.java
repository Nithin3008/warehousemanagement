package com.warehouse.warehousemanagement.dto;

import com.warehouse.warehousemanagement.entity.Stock;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.util.List;

@Mapper(componentModel = "spring")
public interface StockMapper {

    Stock toEntity(StockRequest request);

    @Mapping(source = "product.name", target = "productName")
    @Mapping(source = "zone.name", target = "zoneName")
    @Mapping(source = "warehouse.name", target = "warehouseName")
    StockResponse toResponse(Stock entity);

    @Mapping(source = "product.name", target = "productName")
    @Mapping(source = "zone.name", target = "zoneName")
    @Mapping(source = "warehouse.name", target = "warehouseName")
    List<StockResponse> toResponseList(List<Stock> reponseList);

    void updateStockFromRequest(StockRequest request, @MappingTarget Stock stock);
}
