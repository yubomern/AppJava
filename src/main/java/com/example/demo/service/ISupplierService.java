package com.example.demo.service;

import com.example.demo.dtos.supplier.CreateSupplierDto;
import com.example.demo.dtos.supplier.UpdateSupplierDto;
import com.example.demo.models.Supplier;

import java.util.List;

public interface ISupplierService {
    Supplier createSupplier(CreateSupplierDto createSupplierDto);

    Supplier updateSupplier(UpdateSupplierDto updateSupplierDto, Long id);

    List<Supplier> getAllSuppliers();

    Supplier getSupplierById(Long id);
}