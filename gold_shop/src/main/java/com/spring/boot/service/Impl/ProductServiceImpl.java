package com.spring.boot.service.Impl;

import com.spring.boot.dto.ProductDto;
import com.spring.boot.exception.CustomSystemException;
import com.spring.boot.modelMapper.ProductMapper;
import com.spring.boot.model.Product;
import com.spring.boot.repo.ProductRepo;
import com.spring.boot.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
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

    @Override
    public List<ProductDto> searchProductDtoByName(String searchValue ) {
        if(Objects.isNull(searchValue) || searchValue.isEmpty()) {
            throw new CustomSystemException("searchValue must not be null or empty");
        }
        List<Product> product = productRepo.
                findByNameContainingIgnoreCase(searchValue);
        if(product.isEmpty()) {
            throw new CustomSystemException("product not found");
        }

        return ProductMapper.PRODUCT_MAPPER.toProductDtoList(product);
    }

    @Override
    public ProductDto searchProductDtoByBarcode(String barcode) {
        if(Objects.isNull(barcode) || barcode.isEmpty()) {
            throw new CustomSystemException("barcode must not be null or empty");
        }
        Optional<Product> product = productRepo.findByBarcode(barcode);
        if(product.isEmpty()) {
            throw new CustomSystemException("product not found");
        }
        return ProductMapper.PRODUCT_MAPPER.toProductDto(product.get());
    }


}
