package com.warehouse.warehousemanagement.service.impl;

import com.warehouse.warehousemanagement.entity.Warehouse;
import com.warehouse.warehousemanagement.exception.DuplicateResourceException;
import com.warehouse.warehousemanagement.exception.ResourceNotFoundException;
import com.warehouse.warehousemanagement.repository.WarehouseRepo;
import com.warehouse.warehousemanagement.service.WarehouseService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class WarehouseServiceImpl  implements WarehouseService {
    private final WarehouseRepo warehouseRepo;

    @Override
    public Warehouse createWarehouse(Warehouse warehouse) {
        if(warehouseRepo.findByCity(warehouse.getCity()).isPresent())
            throw new DuplicateResourceException("Warehouse Exists");
        return warehouseRepo.save(warehouse);
    }

    @Override
    public Warehouse getWarehouseById(Long id) {
       return warehouseRepo.findById(id).orElseThrow(()-> new ResourceNotFoundException("Warehouse does not exist"));
    }

    @Override
    public List<Warehouse> getWarehouses() {
        return warehouseRepo.findAll();
    }

    @Override
    public Warehouse updateWarehouse(Long id, Warehouse updateDataWarehouse) {
        Warehouse updateWarehouse=warehouseRepo.findById(id).orElseThrow(()-> new ResourceNotFoundException("Warehouse does not exist"));
        updateWarehouse.setName(updateDataWarehouse.getName());
        updateWarehouse.setCity(updateWarehouse.getCity());
        updateWarehouse.setAddress(updateDataWarehouse.getAddress());
        warehouseRepo.save(updateWarehouse);
        return updateDataWarehouse;
    }

    @Override
    public void deleteWarehouse(Long id) {
        warehouseRepo.findById(id).orElseThrow(()-> new ResourceNotFoundException("Warehouse does not exist"));
        warehouseRepo.deleteById(id);
    }
}
