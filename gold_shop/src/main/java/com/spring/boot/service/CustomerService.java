package com.spring.boot.service;

import com.spring.boot.dto.CustomerDto;

import java.util.List;

public interface CustomerService {
    CustomerDto addCustomer(CustomerDto customerDto);
    CustomerDto updateCustomer(CustomerDto customerDto);
   boolean deleteCustomerById (Long id);
   List<CustomerDto> searchCustomerByName(String name);
}
