package com.warehouse.warehousemanagement.service;

import com.warehouse.warehousemanagement.dto.ZoneRequest;
import com.warehouse.warehousemanagement.dto.ZoneResponse;

import java.util.List;

public interface ZoneService {

    ZoneResponse createZone(ZoneRequest newZone);

    List<ZoneResponse> getAllZones();

    ZoneResponse updateZone(Long id, ZoneRequest updatedZoneData);

    ZoneResponse getZoneById(Long id);

    void deleteZone(Long id);
}
