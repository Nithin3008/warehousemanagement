package com.warehouse.warehousemanagement.service;

import com.warehouse.warehousemanagement.entity.Warehouse;

import java.util.List;

public interface WarehouseService {
    Warehouse createWarehouse(Warehouse newWarehouse);

    Warehouse getWarehouseById(Long id);

    List<Warehouse>getWarehouses();

    Warehouse updateWarehouse(Long id, Warehouse updateDataWarehouse);

    void deleteWarehouse(Long id);
}
