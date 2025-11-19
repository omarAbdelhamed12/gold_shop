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

    @Override
    public ProductDto updateProduct(ProductDto productDto) {
        if (Objects.isNull(productDto.getId())) {
            throw new CustomSystemException("product id must not be null when update product");
        }
        Product existingProduct = productRepo.findById(productDto.getId())
                .orElseThrow(() -> new CustomSystemException("product not found"));

        existingProduct.setName(productDto.getName());
        existingProduct.setBasePrice(productDto.getBasePrice());
        existingProduct.setFinalPrice(productDto.getFinalPrice());
        existingProduct.setKarat(productDto.getKarat());
        existingProduct.setWeight(productDto.getWeight());

        productRepo.save(existingProduct);
        return ProductMapper.PRODUCT_MAPPER.toProductDto(existingProduct);
    }

    @Override
    public boolean deleteProductById(Long id) {
        Optional<Product> product = productRepo.findById(id);
        if (product.isEmpty()) {
            return false;
        }
        productRepo.deleteById(Math.toIntExact(id));
        return true;
    }


}
