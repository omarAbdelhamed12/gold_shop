package com.spring.boot.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Setter
@Getter
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ProductDto {
    private Long id;
    @NotEmpty(message = "product.name.notBlank")
    @Size(min = 2, max = 100, message = "product.name.size")
    private String name;
    @NotNull(message = "product.weight.notNull")
    @Positive(message = "product.weight.positive")
    private Double weight;
    @NotNull(message = "product.karat.notNull")
    @Min(value = 9, message = "product.karat.min")
    @Max(value = 24, message = "product.karat.max")
    private Integer karat;

    @NotNull(message = "product.basePrice.notNull")
    @Positive(message = "product.basePrice.positive")
    private Double basePrice;

    @NotNull(message = "product.finalPrice.notNull")
    @Positive(message = "product.finalPrice.positive")
    private Double finalPrice;
    private String barcode;

   // private List<SaleItemDto> saleItems;
   // private List<PurchaseItemDto> purchaseItems;
}
