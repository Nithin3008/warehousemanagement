package com.warehouse.warehousemanagement.service;

import com.warehouse.warehousemanagement.entity.Zone;

import java.util.List;

public interface ZoneService {

    Zone createZone(Zone newZone);

    List<Zone> getAllZones();

    Zone updateZone(Long id, Zone updatedZoneData);

    Zone getZoneById(Long id);

    void deleteZone(Long id);
}
