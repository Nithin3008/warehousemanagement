package com.warehouse.warehousemanagement.service.impl;

import com.warehouse.warehousemanagement.dto.SupplierMapper;
import com.warehouse.warehousemanagement.dto.SupplierRequest;
import com.warehouse.warehousemanagement.dto.SupplierResponse;
import com.warehouse.warehousemanagement.entity.Supplier;
import com.warehouse.warehousemanagement.exception.DuplicateResourceException;
import com.warehouse.warehousemanagement.exception.ResourceNotFoundException;
import com.warehouse.warehousemanagement.repository.SupplierRepo;
import com.warehouse.warehousemanagement.service.SupplierService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SupplierServiceImpl implements SupplierService {

    private final SupplierRepo supplierRepo;
    private final SupplierMapper supplierMapper;

    @Override
    public SupplierResponse createSupplier(SupplierRequest supplier) {
        if(supplierRepo.existsByEmail(supplier.getEmail()))
            throw new DuplicateResourceException("Supplier Already Exist");
        Supplier newSupplier = supplierMapper.toEntity(supplier);
        return supplierMapper.toResponse( supplierRepo.save(newSupplier));
    }

    @Override
    public List<SupplierResponse> getSupplier() {
        return supplierMapper.toResponseList(supplierRepo.findAll());
    }

    @Override
    public SupplierResponse getSupplierById(Long id) {
        return supplierMapper.toResponse(supplierRepo.findById(id).orElseThrow(()->new ResourceNotFoundException("No Supplier with id not found")));
    }

    @Override
    public SupplierResponse updateSupplier(Long id, SupplierRequest supplierData) {
       Supplier checkSupplier =  supplierRepo.findById(id).orElseThrow(()->new ResourceNotFoundException("No Supplier with id not found"));
       checkSupplier.setName(supplierData.getName());
       checkSupplier.setPhone(supplierData.getPhone());
       checkSupplier.setAddress(supplierData.getAddress());
       return supplierMapper.toResponse(supplierRepo.save(checkSupplier));
    }

    @Override
    public void deleteSupplier(Long id) {
        supplierRepo.findById(id).orElseThrow(()->new ResourceNotFoundException("No Supplier with id not found"));
        supplierRepo.deleteById(id);
    }
}
