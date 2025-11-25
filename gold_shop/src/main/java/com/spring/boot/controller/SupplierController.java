package com.spring.boot.controller;

import com.spring.boot.dto.SupplierDto;
import com.spring.boot.service.SupplierService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/supplier")
public class SupplierController {
    @Autowired
    private SupplierService supplierService;

    @PostMapping("/addSupplier")
    public ResponseEntity<SupplierDto> addSupplier(@RequestBody @Valid SupplierDto supplierDto) {
        return ResponseEntity.created(URI.create("/supplier/addSupplier")).body(supplierService.addSupplier(supplierDto));
    }
    @GetMapping("/searchSupplier")
    public ResponseEntity<List<SupplierDto>> searchSupplier(@RequestParam("searchValue") String searchValue) {
        return ResponseEntity.ok(supplierService.searchSupplier(searchValue));
    }
    @PutMapping("/updateSupplier")
    public ResponseEntity<SupplierDto> updateSupplier(@RequestBody @Valid SupplierDto supplierDto) {
        return ResponseEntity.ok(supplierService.updateSupplier(supplierDto));
    }
}
