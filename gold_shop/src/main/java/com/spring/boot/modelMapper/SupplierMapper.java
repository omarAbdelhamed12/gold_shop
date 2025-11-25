package com.spring.boot.modelMapper;

import com.spring.boot.dto.SupplierDto;
import com.spring.boot.model.Supplier;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface SupplierMapper {
    SupplierMapper SUPPLIER_MAPPER = Mappers.getMapper(SupplierMapper.class);
    Supplier toSupplier(SupplierDto supplierDto);
    SupplierDto toSupplierDto(Supplier supplier);
    List<SupplierDto> toSupplierDtoList(List<Supplier> suppliers);
    List<Supplier> toSupplierList(List<SupplierDto> supplierDtos);
}
