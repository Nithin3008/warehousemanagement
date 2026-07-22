package com.warehouse.warehousemanagement.dto;

import com.warehouse.warehousemanagement.entity.Zone;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ZoneMapper {

    Zone toEntity(ZoneRequest request);

    @Mapping(source = "warehouse.id",  target="warehouseId")
    @Mapping(source = "warehouse.name", target = "warehouseName")
    ZoneResponse toResponse(Zone entity);

    @Mapping(source = "warehouse.id",  target="warehouseId")
    @Mapping(source = "warehouse.name", target = "warehouseName")
    List<ZoneResponse> toResponseList(List<Zone> responsesList);

    void updateZoneFromRequest(ZoneRequest request, @MappingTarget Zone zone);
}
