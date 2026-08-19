package com.example.storage_mangment.model;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "sneaker_models")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class SneakerModel {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String brand;

    @Column(name = "vendor_code", nullable = false, unique = true)
    private String vendorCode;

    @Enumerated(EnumType.STRING)
    private SneakerCategory category;

    @Column(name = "purchase_price", nullable = false)
    private BigDecimal purchasePrice;

    @Column(name = "sale_price", nullable = false)
    private BigDecimal salePrice;

    @OneToMany(mappedBy = "sneakerModel", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<SneakerItem> items = new ArrayList<>();
}
