package com.warehouse.warehousemanagement.service.impl;

import com.warehouse.warehousemanagement.dto.ZoneMapper;
import com.warehouse.warehousemanagement.dto.ZoneRequest;
import com.warehouse.warehousemanagement.dto.ZoneResponse;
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
    private final ZoneMapper zoneMapper;

    @Override
    public ZoneResponse createZone( ZoneRequest newZone) {
        if(zoneRepo.findByName(newZone.getName()).isPresent())
            throw new DuplicateResourceException("Zone Exists");

        Warehouse checkWarehouse =  warehouseRepo.findById(newZone.getWarehouseId()).orElseThrow(()->new ResourceNotFoundException("No Warehouse"));
        Zone newZoneCreate = Zone.builder()
                .name(newZone.getName())
                .warehouse(checkWarehouse)
                .build();
        return zoneMapper.toResponse(zoneRepo.save(newZoneCreate)) ;
    }

    @Override
    public List<ZoneResponse> getAllZones() {
        return zoneMapper.toResponseList(zoneRepo.findAll());
    }

    @Override
    public ZoneResponse updateZone(Long id,  ZoneRequest updatedZoneData) {
        Zone updateZone = zoneRepo.findById(id).orElseThrow(()->new ResourceNotFoundException("Zone doesn't exist"));
        updateZone.setName(updatedZoneData.getName());
        return zoneMapper.toResponse(zoneRepo.save(updateZone));
    }

    @Override
    public ZoneResponse getZoneById(Long id) {
        return zoneMapper.toResponse(zoneRepo.findById(id).orElseThrow(()->new ResourceNotFoundException("Zone doesn't exist")));
    }

    @Override
    public void deleteZone(Long id) {
        zoneRepo.findById(id).orElseThrow(()->new ResourceNotFoundException("Zone doesn't exist"));
        zoneRepo.deleteById(id);
    }
}
