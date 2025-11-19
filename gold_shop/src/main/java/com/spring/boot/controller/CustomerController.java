package com.spring.boot.controller;

import com.spring.boot.dto.CustomerDto;
import com.spring.boot.service.CustomerService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/customer")
public class CustomerController {
    @Autowired
    private CustomerService customerService;

    @PostMapping("/addCustomer")
    public ResponseEntity<CustomerDto> addCustomer(@RequestBody @Valid CustomerDto customerDto) {
        return ResponseEntity.created(URI.create("http://localhost:8080/customer/" )).body(customerService.addCustomer(customerDto));
    }
    @PutMapping("/update")
    public ResponseEntity<CustomerDto> updateCustomer(@RequestBody @Valid CustomerDto customerDto) {
        return ResponseEntity.ok(customerService.updateCustomer(customerDto));
    }
    @DeleteMapping("/deleteById")
    public ResponseEntity<Void> deleteCustomerById(@RequestParam("id")  Long id) {
        return customerService.deleteCustomerById(id)?
                ResponseEntity.noContent().build():
                ResponseEntity.notFound().build();
    }

    @GetMapping("/searchByName")
    public ResponseEntity<List<CustomerDto>> searchCustomer(@RequestParam("name") String name) {
        return ResponseEntity.ok(customerService.searchCustomerByName(name));
    }
}
