package com.spring.boot.repo;

import com.spring.boot.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProductRepo extends JpaRepository<Product, Integer> {
    Optional<Product> findByName(String name);
    Optional<Product> findById(Long id);
    List<Product> findByNameContainingIgnoreCase(String name);
    Optional<Product> findByBarcode(String barcode);

}
