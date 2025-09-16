package com.spring.boot.dto;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class PurchaseDto {
    private Long id;
    private LocalDate purchaseDate;
    private Double totalPrice;

    private Long userId;       // ربط باليوزر
    private Long supplierId;   // ربط بالمورد
}
