package com.spring.boot.service.Impl;

import com.spring.boot.dto.CustomerDto;
import com.spring.boot.exception.CustomSystemException;
import com.spring.boot.model.Customer;
import com.spring.boot.modelMapper.CustomerMapper;
import com.spring.boot.repo.CustomerRepo;
import com.spring.boot.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

@Service
public class CustomerServiceImpl implements CustomerService {

    @Autowired
    private CustomerRepo customerRepo;

    @Override
    public CustomerDto addCustomer(CustomerDto customerDto) {
        if (Objects.nonNull(customerDto.getId())) {
            throw new CustomSystemException("customerId.must.unfounded");
        }
        Optional<Customer> customer = customerRepo.findByName(customerDto.getName());
        if (customer.isPresent()) {
            throw new CustomSystemException("Customer.already.exists");
        }
        Customer customer1 = CustomerMapper.CUSTOMER_MAPPER.toCustomer(customerDto);
        customerRepo.save(customer1);
        return customerDto ;
    }

    @Override
    public CustomerDto updateCustomer(CustomerDto customerDto) {
        if (Objects.isNull(customerDto.getId())) {
            throw new CustomSystemException("CustomerId.must.found");
        }
        Optional<Customer> customer = customerRepo.findById(customerDto.getId());
        if (customer.isEmpty()) {
            throw new CustomSystemException("Customer.not.found");
        }
        Customer customer1 = CustomerMapper.CUSTOMER_MAPPER.toCustomer(customerDto);
        customerRepo.save(customer1);
        return customerDto;
    }

    @Override
    public boolean deleteCustomerById(Long id) {
        Optional<Customer> customer = customerRepo.findById(id);
        if (customer.isEmpty()) {
            return false;

        }
        customerRepo.deleteById(Math.toIntExact(id));
        return false;
    }

    @Override
    public List<CustomerDto> searchCustomerByName(String name) {
        if (Objects.isNull(name) || name.isEmpty()) {
            throw new CustomSystemException("Customer.not.found");
        }
        List<Customer> customers = customerRepo.findByNameContainingIgnoreCase(name);
        if (customers.isEmpty()) {
            throw new CustomSystemException("Customer.not.found");
        }
        return CustomerMapper.CUSTOMER_MAPPER.toCustomerDtoList(customers) ;
    }


}
