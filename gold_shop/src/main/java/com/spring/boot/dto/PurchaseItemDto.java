package com.spring.boot.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PurchaseItemDto {
    private Long id;
    private Double weight;
    private Integer karat;
    private Double unitPrice;
    private Double subtotal;

    private Long productId;   // ربط بالمنتج
    private Long purchaseId;  // ربط بالشراء
}


