package com.warehouse.warehousemanagement.dto;

import com.warehouse.warehousemanagement.entity.PurchaseOrder;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.util.List;

@Mapper(componentModel = "spring")
public interface PurchaseOrderMapper {

    PurchaseOrder toEntity(PurchaseOrderRequest request);

    @Mapping(source = "product.name", target = "productName")
    @Mapping(source = "warehouse.name", target = "warehouseName")
    @Mapping(source = "user.name",target = "userName")
    PurchaseOrderResponse toResponse(PurchaseOrder entity);

    @Mapping(source = "product.name", target = "productName")
    @Mapping(source = "warehouse.name", target = "warehouseName")
    @Mapping(source = "user.name",target = "userName")
    List<PurchaseOrderResponse> toResponseList(List<PurchaseOrder> toResponseList);
}
