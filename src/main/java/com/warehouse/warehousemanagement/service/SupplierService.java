package com.warehouse.warehousemanagement.service;

import com.warehouse.warehousemanagement.dto.SupplierRequest;
import com.warehouse.warehousemanagement.dto.SupplierResponse;
import com.warehouse.warehousemanagement.entity.Supplier;

import java.util.List;

public interface SupplierService {
    SupplierResponse createSupplier(SupplierRequest supplier);

    List<SupplierResponse> getSupplier();

    SupplierResponse getSupplierById(Long id);

    SupplierResponse updateSupplier(Long id,  SupplierRequest supplierData);

    void deleteSupplier(Long id);


}
