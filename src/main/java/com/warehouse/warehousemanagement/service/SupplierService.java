package com.warehouse.warehousemanagement.service;

import com.warehouse.warehousemanagement.entity.Supplier;

import java.util.List;

public interface SupplierService {
    Supplier createSupplier(Supplier supplier);

    List<Supplier> getSupplier();

    Supplier getSupplierById(Long id);

    Supplier updateSupplier(Long id,  Supplier supplierData);

    void deleteSupplier(Long id);


}
