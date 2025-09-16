package com.spring.boot.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SaleItemDto {
    private Long id;
    private Double weight;
    private Integer karat;
    private Double unitPrice;

    private Long productId;  // ربط بالمنتج
    private Long saleId;     // ربط بالعملية
}
