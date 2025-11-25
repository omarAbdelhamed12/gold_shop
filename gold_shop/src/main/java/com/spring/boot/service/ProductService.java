package com.spring.boot.service;

import com.spring.boot.dto.ProductDto;

import java.util.List;

public interface ProductService {
    ProductDto addProduct(ProductDto productDto);
    ProductDto updateProduct(ProductDto productDto);
    boolean deleteProductById(Long id);
    List<ProductDto> searchProductDtoByName(String searchValue);
    ProductDto searchProductDtoByBarcode(String barcode);
}
