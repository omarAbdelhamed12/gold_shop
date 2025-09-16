package com.spring.boot.dto;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.util.List;

@Getter
@Setter
public class SaleDto {

    private Long id;
    private LocalDate saleDate;
    private String paymentMethod;

    private Long userId;      // ID فقط من الـ User
    private Long customerId;  // ID فقط من الـ Customer

    private List<SaleItemDto> items; // العناصر المباعة
}