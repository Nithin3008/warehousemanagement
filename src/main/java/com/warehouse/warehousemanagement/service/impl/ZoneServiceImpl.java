package com.warehouse.warehousemanagement.service.impl;

import com.warehouse.warehousemanagement.entity.Warehouse;
import com.warehouse.warehousemanagement.entity.Zone;
import com.warehouse.warehousemanagement.exception.DuplicateResourceException;
import com.warehouse.warehousemanagement.exception.ResourceNotFoundException;
import com.warehouse.warehousemanagement.repository.WarehouseRepo;
import com.warehouse.warehousemanagement.repository.ZoneRepo;
import com.warehouse.warehousemanagement.service.ZoneService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@RequiredArgsConstructor
@Service
public class ZoneServiceImpl implements ZoneService {

    private final ZoneRepo zoneRepo;
    private final WarehouseRepo warehouseRepo;
    @Override
    public Zone createZone(Zone newZone) {
        if(zoneRepo.findByName(newZone.getName()).isPresent())
            throw new DuplicateResourceException("Zone Exists");

        Warehouse checkWarehouse =  warehouseRepo.findById(newZone.getWarehouse().getId()).orElseThrow(()->new ResourceNotFoundException("No Warehouse"));
        newZone.setWarehouse(checkWarehouse);
        return zoneRepo.save(newZone);
    }

    @Override
    public List<Zone> getAllZones() {
        return zoneRepo.findAll();
    }

    @Override
    public Zone updateZone(Long id, Zone updatedZoneData) {
        Zone updateZone = zoneRepo.findById(id).orElseThrow(()->new ResourceNotFoundException("Zone doesn't exist"));
        updateZone.setName(updatedZoneData.getName());
        return zoneRepo.save(updateZone);
    }

    @Override
    public Zone getZoneById(Long id) {
        return zoneRepo.findById(id).orElseThrow(()->new ResourceNotFoundException("Zone doesn't exist"));
    }

    @Override
    public void deleteZone(Long id) {
        zoneRepo.findById(id).orElseThrow(()->new ResourceNotFoundException("Zone doesn't exist"));
        zoneRepo.deleteById(id);
    }
}
