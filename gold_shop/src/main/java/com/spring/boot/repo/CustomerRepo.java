package com.spring.boot.repo;

import com.spring.boot.model.Customer;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CustomerRepo  extends CrudRepository<Customer,Integer> {
    Optional<Customer> findByName(String name);
    List<Customer> findByNameContainingIgnoreCase(String  name);
    Optional<Customer> findByPhone(String phone);
    Optional<Customer>findById(Long  id);

}
