package com.spring.boot.service;

import com.spring.boot.dto.ProductDto;

public interface ProductService {
    ProductDto addProduct(ProductDto productDto);
    ProductDto updateProduct(ProductDto productDto);
    boolean deleteProductById(Long id);
}
