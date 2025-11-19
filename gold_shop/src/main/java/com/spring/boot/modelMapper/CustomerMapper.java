package com.spring.boot.modelMapper;

import com.spring.boot.dto.CustomerDto;
import com.spring.boot.model.Customer;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface CustomerMapper {

    CustomerMapper CUSTOMER_MAPPER = Mappers.getMapper(CustomerMapper.class);
    Customer toCustomer(CustomerDto customerDto);
    CustomerDto toCustomerDto(Customer customer);
    List<CustomerDto> toCustomerDtoList(List<Customer> customerList);
    List<Customer> toCustomerList(List<CustomerDto> customerDtoList);
}
