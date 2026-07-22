package com.warehouse.warehousemanagement.dto;


import com.warehouse.warehousemanagement.entity.Supplier;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

import java.util.List;

@Mapper(componentModel = "spring")
public interface SupplierMapper {

    Supplier toEntity(SupplierRequest request);

    SupplierResponse toResponse(Supplier entity);

    List<SupplierResponse> toResponseList(List<Supplier> responseList);
    void updateSupplierFromRequest(SupplierRequest request, @MappingTarget Supplier supplier);

}
