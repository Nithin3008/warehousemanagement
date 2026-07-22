package com.warehouse.warehousemanagement.service;

import com.warehouse.warehousemanagement.dto.WarehouseRequest;
import com.warehouse.warehousemanagement.dto.WarehouseResponse;

import java.util.List;

public interface WarehouseService {
    WarehouseResponse createWarehouse(WarehouseRequest newWarehouse);

    WarehouseResponse getWarehouseById(Long id);

    List<WarehouseResponse>getWarehouses();

    WarehouseResponse updateWarehouse(Long id, WarehouseRequest updateDataWarehouse);

    void deleteWarehouse(Long id);
}
