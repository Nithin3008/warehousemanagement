package com.warehouse.warehousemanagement.dto;

import com.warehouse.warehousemanagement.entity.Warehouse;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

import java.util.List;

@Mapper(componentModel = "spring")
public interface WarehouseMapper {

    Warehouse toEntity(WarehouseRequest request);

    WarehouseResponse toResponse(Warehouse entity);

    List<WarehouseResponse> toResponseList(List<Warehouse> responseList);;

    void updateWarehouseFromRequest(WarehouseRequest request, @MappingTarget Warehouse warehouse);

}
