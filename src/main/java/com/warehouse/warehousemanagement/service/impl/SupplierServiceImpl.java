package com.warehouse.warehousemanagement.service.impl;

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
    @Override
    public Supplier createSupplier(Supplier supplier) {
        if(supplierRepo.existsByEmail(supplier.getEmail()))
            throw new DuplicateResourceException("Supplier Already Exist");
        return supplierRepo.save(supplier);
    }

    @Override
    public List<Supplier> getSupplier() {
        return supplierRepo.findAll();
    }

    @Override
    public Supplier getSupplierById(Long id) {
        return supplierRepo.findById(id).orElseThrow(()->new ResourceNotFoundException("No Supplier with id not found"));
    }

    @Override
    public Supplier updateSupplier(Long id, Supplier supplierData) {
       Supplier checkSupplier =  supplierRepo.findById(id).orElseThrow(()->new ResourceNotFoundException("No Supplier with id not found"));
       checkSupplier.setName(supplierData.getName());
       checkSupplier.setPhone(supplierData.getPhone());
       checkSupplier.setAddress(supplierData.getAddress());
       return supplierRepo.save(checkSupplier);
    }

    @Override
    public void deleteSupplier(Long id) {
        supplierRepo.findById(id).orElseThrow(()->new ResourceNotFoundException("No Supplier with id not found"));
        supplierRepo.deleteById(id);
    }
}
