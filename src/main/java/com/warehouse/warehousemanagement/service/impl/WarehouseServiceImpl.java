package com.warehouse.warehousemanagement.service.impl;

import com.warehouse.warehousemanagement.dto.WarehouseMapper;
import com.warehouse.warehousemanagement.dto.WarehouseRequest;
import com.warehouse.warehousemanagement.dto.WarehouseResponse;
import com.warehouse.warehousemanagement.entity.Warehouse;
import com.warehouse.warehousemanagement.exception.DuplicateResourceException;
import com.warehouse.warehousemanagement.exception.ResourceNotFoundException;
import com.warehouse.warehousemanagement.repository.WarehouseRepo;
import com.warehouse.warehousemanagement.service.WarehouseService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class WarehouseServiceImpl  implements WarehouseService {

    private final WarehouseRepo warehouseRepo;
    private final WarehouseMapper warehouseMapper;

    @Override
    public WarehouseResponse createWarehouse( WarehouseRequest warehouse) {
        if(warehouseRepo.findByCity(warehouse.getCity()).isPresent())
            throw new DuplicateResourceException("Warehouse Exists");
        Warehouse newWarehouse = warehouseMapper.toEntity(warehouse);
        return warehouseMapper.toResponse( warehouseRepo.save(newWarehouse));
    }

    @Override
    public WarehouseResponse getWarehouseById(Long id) {
       return warehouseMapper.toResponse(warehouseRepo.findById(id).orElseThrow(()-> new ResourceNotFoundException("Warehouse does not exist")));
    }

    @Override
    public List<WarehouseResponse> getWarehouses() {
        return warehouseMapper.toResponseList( warehouseRepo.findAll());
    }

    @Override
    public WarehouseResponse updateWarehouse(Long id, WarehouseRequest updateDataWarehouse) {
        Warehouse updateWarehouse=warehouseRepo.findById(id).orElseThrow(()-> new ResourceNotFoundException("Warehouse does not exist"));
        updateWarehouse.setName(updateDataWarehouse.getName());
        updateWarehouse.setCity(updateWarehouse.getCity());
        updateWarehouse.setAddress(updateDataWarehouse.getAddress());
        return warehouseMapper.toResponse( warehouseRepo.save(updateWarehouse));
    }

    @Override
    public void deleteWarehouse(Long id) {
        warehouseRepo.findById(id).orElseThrow(()-> new ResourceNotFoundException("Warehouse does not exist"));
        warehouseRepo.deleteById(id);
    }
}
