package com.spring.boot.service.Impl;

import com.spring.boot.dto.SupplierDto;
import com.spring.boot.exception.CustomSystemException;
import com.spring.boot.model.Supplier;
import com.spring.boot.modelMapper.SupplierMapper;
import com.spring.boot.repo.SupplierRepo;
import com.spring.boot.service.SupplierService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

@Service
public class SupplierServiceImpl  implements SupplierService {
    @Autowired
    private SupplierRepo supplierRepo;

    @Override
    public SupplierDto addSupplier(SupplierDto supplierDto) {
        if(Objects.nonNull(supplierDto.getId())){
            throw new CustomSystemException("Supplier id  must be null");
        }
        Optional<Supplier> supplier = supplierRepo.findByName(supplierDto.getName());
        if(supplier.isPresent()){
            throw new CustomSystemException("Supplier is already exist");
        }
        Supplier supplier1 = SupplierMapper.SUPPLIER_MAPPER.toSupplier(supplierDto);
        supplierRepo.save(supplier1);
        return supplierDto;
    }

    @Override
    public List<SupplierDto> searchSupplier(String searchValue) {
        if(Objects.isNull(searchValue) || searchValue.isEmpty() ){
            throw new CustomSystemException("Supplier must not be null or empty");
        }
        List<Supplier> suppliers = supplierRepo.findByNameContainingIgnoreCase(searchValue);
        if(suppliers.isEmpty()){
            throw new CustomSystemException("Supplier not found");
        }
        return SupplierMapper.SUPPLIER_MAPPER.toSupplierDtoList(suppliers);
    }

    @Override
    public SupplierDto updateSupplier(SupplierDto supplierDto) {
        if(Objects.isNull(supplierDto.getId())){
            throw new CustomSystemException("Supplier id must be  not null");
        }
        Optional<Supplier> supplier = supplierRepo.findById(supplierDto.getId());
        if(supplier.isEmpty()){
            throw new CustomSystemException("Supplier not found");
        }
        Supplier supplier1 = SupplierMapper.SUPPLIER_MAPPER.toSupplier(supplierDto);
        supplierRepo.save(supplier1);
        return supplierDto;
    }
}
