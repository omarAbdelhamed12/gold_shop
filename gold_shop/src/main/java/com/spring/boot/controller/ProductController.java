package com.spring.boot.controller;

import com.spring.boot.dto.ProductDto;
import com.spring.boot.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/product")
public class ProductController {

    @Autowired
    private ProductService productService;

    @PostMapping("/addProduct")
    public ResponseEntity<ProductDto> addProduct(@RequestBody @Valid ProductDto productDto) {
        return ResponseEntity.created(URI.create("/product/addProduct")).body(productService.addProduct(productDto));

    }
    @PutMapping("/update")
    public ResponseEntity<ProductDto> updateProduct(@RequestBody @Valid ProductDto productDto) {
        return ResponseEntity.ok(productService.updateProduct(productDto));
    }
    @DeleteMapping("/deleteProduct")
    public ResponseEntity<ProductDto> deleteProduct(@RequestParam("id") @Valid Long id) {
        return productService.deleteProductById(id)?
                ResponseEntity.noContent().build():
                ResponseEntity.notFound().build();
    }

    @GetMapping("/searchProductByName")
    public ResponseEntity<List<ProductDto>> searchProduct(@RequestParam("searchValue") @Valid String searchValue) {
        return ResponseEntity.ok(productService.searchProductDtoByName(searchValue));
    }
    @GetMapping("/searchProductByBarcode")
    public ResponseEntity< ProductDto> searchProductByBarcode(@RequestParam("barcode") @Valid String barcode) {
        return ResponseEntity.ok(productService.searchProductDtoByBarcode(barcode));
    }

}
