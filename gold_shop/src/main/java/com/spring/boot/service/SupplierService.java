package com.spring.boot.service;

import com.spring.boot.dto.SupplierDto;

import java.util.List;

public interface SupplierService {
    SupplierDto addSupplier(SupplierDto supplierDto);
    List<SupplierDto> searchSupplier(String searchValue);
    SupplierDto updateSupplier(SupplierDto supplierDto);
}
