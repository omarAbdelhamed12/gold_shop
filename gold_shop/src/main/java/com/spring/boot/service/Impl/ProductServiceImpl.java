package com.spring.boot.service.Impl;

import com.spring.boot.dto.ProductDto;
import com.spring.boot.exception.CustomSystemException;
import com.spring.boot.modelMapper.ProductMapper;
import com.spring.boot.model.Product;
import com.spring.boot.repo.ProductRepo;
import com.spring.boot.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Objects;
import java.util.Optional;

@Service
public class ProductServiceImpl implements ProductService {
    @Autowired
    private ProductRepo productRepo;

    @Override
    public ProductDto addProduct(ProductDto productDto) {
        if (Objects.nonNull(productDto.getId())) {
            throw new CustomSystemException("product id must be null when add product");
        }

        Optional<Product> product = productRepo.findByName(productDto.getName());
        if (product.isPresent()) {
            throw new CustomSystemException("product name already exist");
        }

        // الحفظ الأول علشان يتولد id
        Product saved = productRepo.save(ProductMapper.PRODUCT_MAPPER.toProduct(productDto));

        // توليد barcode بعد ما id اتولد
        saved.setBarcode("PRD-" + saved.getId());

        // الحفظ الثاني علشان barcode يتخزن
        saved = productRepo.save(saved);

        return ProductMapper.PRODUCT_MAPPER.toProductDto(saved);
    }


 
}
