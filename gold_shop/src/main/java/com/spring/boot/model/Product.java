package com.spring.boot.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Entity
@Getter
@Setter
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private String name;
    @Column(nullable = false)
    private Double weight;
    @Column(nullable = false)
    private Integer karat;
    @Column(nullable = false)
    private Double basePrice;
    @Column(nullable = false)
    private Double finalPrice;
     private String barcode;

    @OneToMany(mappedBy = "product")
    private List<SaleItem> saleItems;

    @OneToMany(mappedBy = "product")
    private List<PurchaseItem> purchaseItems;


}
