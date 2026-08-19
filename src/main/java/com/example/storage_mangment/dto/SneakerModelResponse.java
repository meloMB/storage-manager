package com.example.storage_mangment.dto;


import com.example.storage_mangment.model.SneakerCategory;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SneakerModelResponse {

    private Long id;
    private String name;
    private String brand;
    private String vendorCode;
    private SneakerCategory category;
    private BigDecimal purchasePrice;
    private BigDecimal salePrice;
    private List<SneakerItemResponse> items;
}
